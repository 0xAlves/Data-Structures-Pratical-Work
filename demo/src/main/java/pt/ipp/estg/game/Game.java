package pt.ipp.estg.game;

import datastructures.exceptions.EmptyCollectionException;
import datastructures.implementations.lists.ArrayUnorderedList;
import datastructures.implementations.queue.LinkedQueue;
import datastructures.implementations.stack.LinkedStack;
import datastructures.implementations.tree.ArrayHeap;
import java.util.Iterator;
import pt.ipp.estg.model.GameMap;
import pt.ipp.estg.model.GameRules;
import pt.ipp.estg.model.HazardEvent;
import pt.ipp.estg.model.Location;
import pt.ipp.estg.model.Resource;
import pt.ipp.estg.model.Survivor;
import pt.ipp.estg.model.Trail;

/**
 * Motor de uma partida da "Fuga do Vulcão". Aplica as regras do enunciado e
 * mantém todas as estruturas de dados do jogo.
 *
 * <h2>Estruturas de dados usadas (e porquê)</h2>
 * <table border="1">
 * <caption>Requisitos funcionais → estrutura</caption>
 * <tr><th>Requisito</th><th>Estrutura</th><th>Justificação</th></tr>
 * <tr><td>Mapa dinâmico</td><td>Rede com matriz de adjacência
 * ({@code Network})</td><td>alterar/consultar o custo de um caminho é
 * O(1)</td></tr>
 * <tr><td>Caminho de menor custo</td><td>Dijkstra com min-heap
 * ({@code ArrayHeap})</td><td>recalculado a pedido sobre o mapa atual</td></tr>
 * <tr><td>Sobrevivente mais urgente</td><td>Min-heap
 * {@code ArrayHeap<UrgencyEntry>}</td><td>consulta O(1), inserção O(log
 * n)</td></tr>
 * <tr><td>Eventos pela ordem</td><td>Fila {@code LinkedQueue}</td><td>FIFO:
 * o primeiro evento a sair é o próximo a ocorrer</td></tr>
 * <tr><td>Recursos (último apanhado = primeiro usado)</td><td>Pilha
 * {@code LinkedStack}</td><td>LIFO por definição</td></tr>
 * <tr><td>Desfazer o último movimento</td><td>Pilha
 * {@code LinkedStack<MoveRecord>}</td><td>o último movimento feito é o
 * primeiro a desfazer</td></tr>
 * <tr><td>Visitado mais próximo da extração</td><td>Min-heap
 * {@code ArrayHeap<VisitedEntry>}</td><td>consulta O(1) sem percorrer os
 * visitados</td></tr>
 * <tr><td>Histórico de decisões</td><td>Lista
 * {@code ArrayUnorderedList}</td><td>inserção no fim O(1) (amortizado) e
 * percurso pela ordem cronológica</td></tr>
 * </table>
 *
 * <h2>Estrutura de um turno</h2>
 * <ol>
 * <li>O jogador escolhe uma ação.</li>
 * <li>Se houver tempo, a ação é executada; senão, é rejeitada e o turno não
 * avança. Um movimento fica <i>pendente</i> até ser confirmado
 * ({@link #confirmMove()}) ou desfeito ({@link #undoMove()}).</li>
 * <li>O tempo restante é atualizado.</li>
 * <li>A urgência dos sobreviventes disponíveis diminui 1.</li>
 * <li>São aplicados os eventos agendados para o turno.</li>
 * <li>Verifica-se o fim do jogo.</li>
 * </ol>
 */
public class Game {

    private final GameMap map;
    private final GameRules rules;
    private final ArrayUnorderedList<Survivor> allSurvivors;

    private Location current;
    private int timeRemaining;
    private int rescuedScore;
    private int completedTurns;
    private boolean ropeActive;
    private GameStatus status;
    private String endReason;
    private int sequence;

    /**
     * Recursos do jogador: o topo é o último apanhado (o próximo a usar).
     */
    private final LinkedStack<Resource> inventory = new LinkedStack<>();

    /**
     * Movimentos ainda não confirmados (para desfazer).
     */
    private final LinkedStack<MoveRecord> pendingMoves = new LinkedStack<>();

    /**
     * Eventos de perigo por processar, pela ordem em que vão ocorrer.
     */
    private final LinkedQueue<HazardEvent> eventQueue = new LinkedQueue<>();

    /**
     * Min-heap de urgência dos sobreviventes (remoção preguiçosa).
     */
    private final ArrayHeap<UrgencyEntry> urgencyHeap = new ArrayHeap<>();

    /**
     * Min-heap dos locais visitados por custo até à extração.
     */
    private final ArrayHeap<VisitedEntry> visitedHeap = new ArrayHeap<>();

    /**
     * Histórico cronológico de decisões.
     */
    private final ArrayUnorderedList<Decision> decisions = new ArrayUnorderedList<>();

    private final ArrayUnorderedList<EventOutcome> processedEvents = new ArrayUnorderedList<>();
    private final ArrayUnorderedList<EventOutcome> sufferedEvents = new ArrayUnorderedList<>();
    private final ArrayUnorderedList<UsedResource> usedResources = new ArrayUnorderedList<>();
    private final ArrayUnorderedList<Survivor> rescued = new ArrayUnorderedList<>();
    private final ArrayUnorderedList<Survivor> lost = new ArrayUnorderedList<>();
    private final ArrayUnorderedList<Location> visitOrder = new ArrayUnorderedList<>();
    private ArrayUnorderedList<EventOutcome> lastTurnEvents = new ArrayUnorderedList<>();
    private Decision lastDecision;
    private final GameObserver observer;

    /**
     * Cria uma partida sem observador.
     *
     * @param map o mapa (é alterado durante a partida: usar um mapa acabado de
     * carregar)
     */
    public Game(GameMap map) {
        this(map, null);
    }

    /**
     * Cria uma partida e prepara o estado inicial (turno 0).
     *
     * @param map o mapa (é alterado durante a partida: usar um mapa acabado de
     * carregar)
     * @param observer observador (pode ser null)
     */
    public Game(GameMap map, GameObserver observer) {
        if (map.getStart() == null || map.getExtraction() == null) {
            throw new IllegalArgumentException("O mapa tem de ter ponto de partida e ponto de extração");
        }
        this.map = map;
        this.rules = map.getRules();
        this.observer = observer;
        this.current = map.getStart();
        this.timeRemaining = map.getInitialTime();
        this.status = GameStatus.IN_PROGRESS;
        this.endReason = "";
        this.allSurvivors = map.getAllSurvivors();

        buildEventQueue();
        for (Survivor s : allSurvivors) {
            if (s.isAvailable()) {
                urgencyHeap.addElement(new UrgencyEntry(s, completedTurns + s.getTurnsRemaining(), sequence++));
            }
        }
        visit(current);

        if (observer != null) {
            observer.onGameStart(this);
        }
    }

    /**
     * Ordena os eventos por turno (min-heap; empates pela ordem do ficheiro) e
     * coloca-os na fila.
     */
    private void buildEventQueue() {
        ArrayHeap<EventOrderEntry> sorter = new ArrayHeap<>();
        int order = 0;
        for (HazardEvent e : map.getEvents()) {
            sorter.addElement(new EventOrderEntry(e, order++));
        }
        try {
            while (!sorter.isEmpty()) {
                eventQueue.enqueue(sorter.removeMin().getEvent());
            }
        } catch (EmptyCollectionException ex) {
            // impossível: verificado com isEmpty()
        }
    }

    // ==================================================================
    // Ações
    // ==================================================================
    /**
     * Passo 2 de um movimento: move o jogador para um local adjacente e paga o
     * custo atual do caminho (com o desconto da corda, se ativa). O movimento
     * fica pendente até {@link #confirmMove()} ou {@link #undoMove()}.
     *
     * @param destination local adjacente
     * @return resultado (falha se não for adjacente, estiver bloqueado ou não
     * houver tempo)
     */
    public ActionResult move(Location destination) {
        ActionResult check = checkCanAct();
        if (check != null) {
            return check;
        }
        if (destination == null) {
            return ActionResult.fail("Destino inválido.");
        }
        Trail trail = map.findTrail(current, destination);
        if (trail == null) {
            return ActionResult.fail(destination.getName() + " não é adjacente a " + current.getName()
                    + ". Só se pode mover um local de cada vez.");
        }
        if (!trail.isActive()) {
            return ActionResult.fail("O caminho " + current.getName() + " - " + destination.getName()
                    + " está bloqueado pela lava.");
        }
        int cost = getEffectiveMoveCost(trail);
        if (cost > timeRemaining) {
            return ActionResult.fail("Tempo insuficiente: o movimento custa " + cost + " e só tem "
                    + timeRemaining + ". Escolha outra ação.");
        }

        pendingMoves.push(new MoveRecord(current, destination, cost, ropeActive));
        timeRemaining -= cost;
        ropeActive = false;
        current = destination;
        return ActionResult.ok("Moveu-se para " + destination.getName() + " (custo " + cost
                + "). Confirme ou desfaça o movimento.");
    }

    /**
     * Desfaz o movimento pendente: volta ao local anterior sem custo (o tempo e
     * a corda são repostos). O turno não avança.
     *
     * @return resultado
     */
    public ActionResult undoMove() {
        if (pendingMoves.isEmpty()) {
            return ActionResult.fail("Não há nenhum movimento por confirmar.");
        }
        try {
            MoveRecord record = pendingMoves.pop();
            current = record.getFrom();
            timeRemaining += record.getCost();
            ropeActive = record.wasRopeActive();
            return ActionResult.ok("Movimento desfeito: voltou a " + current.getName() + " sem custo.");
        } catch (EmptyCollectionException ex) {
            return ActionResult.fail("Não há nenhum movimento por confirmar.");
        }
    }

    /**
     * Confirma o movimento pendente e termina o turno (passos 3 a 6).
     *
     * @return resultado
     */
    public ActionResult confirmMove() {
        if (pendingMoves.isEmpty()) {
            return ActionResult.fail("Não há nenhum movimento por confirmar.");
        }
        MoveRecord record;
        try {
            record = pendingMoves.pop();
        } catch (EmptyCollectionException ex) {
            return ActionResult.fail("Não há nenhum movimento por confirmar.");
        }
        visit(record.getTo());
        String text = "Mover: " + record.getFrom().getName() + " -> " + record.getTo().getName();
        if (record.wasRopeActive()) {
            text += " (com corda)";
        }
        Decision d = new Decision(getCurrentTurn(), ActionType.MOVE, text, record.getCost());
        d.setMove(record.getFrom(), record.getTo());
        finishTurn(d);
        return ActionResult.ok(text + " confirmado.");
    }

    /**
     * Resgata um sobrevivente disponível no local atual (custo fixo
     * {@link GameRules#getRescueCost()}).
     *
     * @param survivor o sobrevivente; se null, resgata o mais urgente do local
     * @return resultado
     */
    public ActionResult rescue(Survivor survivor) {
        ActionResult check = checkCanAct();
        if (check != null) {
            return check;
        }
        Survivor target = survivor != null ? survivor : current.getMostUrgentAvailableSurvivor();
        if (target == null) {
            return ActionResult.fail("Não há sobreviventes disponíveis em " + current.getName() + ".");
        }
        if (!target.getLocation().equals(current)) {
            return ActionResult.fail(target.getName() + " não está no local atual.");
        }
        if (!target.isAvailable()) {
            return ActionResult.fail(target.getName() + " já não está disponível.");
        }
        int cost = rules.getRescueCost();
        if (cost > timeRemaining) {
            return ActionResult.fail("Tempo insuficiente: o resgate custa " + cost + " e só tem "
                    + timeRemaining + ".");
        }

        timeRemaining -= cost;
        target.rescue(getCurrentTurn());
        rescuedScore += target.getValue();
        rescued.addToRear(target);

        String text = "Resgatar " + target.getName() + " (" + current.getName() + ")";
        Decision d = new Decision(getCurrentTurn(), ActionType.RESCUE, text, cost);
        d.setSurvivor(target);
        finishTurn(d);
        return ActionResult.ok(text + ": +" + target.getValue() + " pontos.");
    }

    /**
     * Apanha um recurso do local atual (sem custo). Fica no topo da pilha de
     * recursos.
     *
     * @param resource o recurso; se null, apanha o primeiro do local
     * @return resultado
     */
    public ActionResult pickUp(Resource resource) {
        ActionResult check = checkCanAct();
        if (check != null) {
            return check;
        }
        Resource target = resource;
        if (target == null) {
            Iterator<Resource> it = current.getResources().iterator();
            target = it.hasNext() ? it.next() : null;
        }
        if (target == null) {
            return ActionResult.fail("Não há recursos em " + current.getName() + ".");
        }
        if (!current.removeResource(target)) {
            return ActionResult.fail(target.getDescription() + " não está em " + current.getName() + ".");
        }
        inventory.push(target);

        String text = "Apanhar " + target.getDescription();
        Decision d = new Decision(getCurrentTurn(), ActionType.PICK_UP, text, 0);
        d.setResource(target);
        finishTurn(d);
        return ActionResult.ok(text + ".");
    }

    /**
     * Usa o último recurso apanhado (topo da pilha). Os efeitos são:
     * <ul>
     * <li>AGUA: +{@link GameRules#getWaterTimeBonus()} de tempo;</li>
     * <li>CORDA: o próximo movimento custa menos
     * {@link GameRules#getRopeDiscountPercent()}% (não acumula);</li>
     * <li>KIT_MEDICO: +{@link GameRules#getMedkitExtraTurns()} turnos ao
     * sobrevivente disponível mais urgente do local atual (exige que exista
     * um).</li>
     * </ul>
     * Se o recurso não puder ter efeito, a ação é rejeitada e o recurso não é
     * gasto.
     *
     * @return resultado
     */
    public ActionResult useResource() {
        ActionResult check = checkCanAct();
        if (check != null) {
            return check;
        }
        Resource top = peekInventory();
        if (top == null) {
            return ActionResult.fail("Não tem recursos para usar.");
        }

        String effect;
        Survivor target = null;
        switch (top.getType()) {
            case AGUA:
                timeRemaining += rules.getWaterTimeBonus();
                effect = "+" + rules.getWaterTimeBonus() + " de tempo";
                break;
            case CORDA:
                if (ropeActive) {
                    return ActionResult.fail("Já tem uma corda ativa para o próximo movimento.");
                }
                ropeActive = true;
                effect = "próximo movimento custa -" + rules.getRopeDiscountPercent() + "%";
                break;
            case KIT_MEDICO:
                target = current.getMostUrgentAvailableSurvivor();
                if (target == null) {
                    return ActionResult.fail("O kit médico só pode ser usado num local com um sobrevivente disponível.");
                }
                target.extendUrgency(rules.getMedkitExtraTurns());
                urgencyHeap.addElement(new UrgencyEntry(target,
                        completedTurns + target.getTurnsRemaining(), sequence++));
                effect = "+" + rules.getMedkitExtraTurns() + " turnos para " + target.getName();
                break;
            default:
                return ActionResult.fail("Tipo de recurso desconhecido.");
        }

        try {
            inventory.pop();
        } catch (EmptyCollectionException ex) {
            return ActionResult.fail("Não tem recursos para usar.");
        }
        usedResources.addToRear(new UsedResource(top, getCurrentTurn(), effect));

        String text = "Usar " + top.getDescription() + ": " + effect;
        Decision d = new Decision(getCurrentTurn(), ActionType.USE_RESOURCE, text, 0);
        d.setResource(top);
        d.setSurvivor(target);
        finishTurn(d);
        return ActionResult.ok(text + ".");
    }

    /**
     * Consulta os locais conhecidos (sem custo de tempo, mas gasta o turno —
     * serve também para "esperar" por um evento que abra caminho).
     *
     * @return resultado cuja mensagem é a descrição dos locais conhecidos
     */
    public ActionResult consult() {
        ActionResult check = checkCanAct();
        if (check != null) {
            return check;
        }
        String description = describeKnownMap();
        finishTurn(new Decision(getCurrentTurn(), ActionType.CONSULT, "Consultar locais conhecidos", 0));
        return ActionResult.ok(description);
    }

    /**
     * Termina a partida por desistência do jogador (derrota).
     */
    public void giveUp() {
        if (status == GameStatus.IN_PROGRESS) {
            if (!pendingMoves.isEmpty()) {
                undoMove();
            }
            status = GameStatus.DEFEAT;
            endReason = "O jogador desistiu.";
            if (observer != null) {
                observer.onTurnEnd(this);
            }
        }
    }

    /**
     * Verifica se é possível executar uma nova ação.
     *
     * @return null se for possível; senão o resultado de falha
     */
    private ActionResult checkCanAct() {
        if (status != GameStatus.IN_PROGRESS) {
            return ActionResult.fail("A partida já terminou.");
        }
        if (!pendingMoves.isEmpty()) {
            return ActionResult.fail("Tem um movimento por confirmar: confirme-o ou desfaça-o primeiro.");
        }
        return null;
    }

    // ==================================================================
    // Turno
    // ==================================================================
    /**
     * Passos 3 a 6 do turno: o tempo já foi atualizado pela ação; diminui a
     * urgência dos sobreviventes, processa os eventos do turno, regista a
     * decisão e verifica o fim do jogo.
     *
     * @param decision a decisão tomada neste turno
     */
    private void finishTurn(Decision decision) {
        int turn = getCurrentTurn();

        // passo 4: urgência
        for (Survivor s : allSurvivors) {
            if (s.decreaseUrgency()) {
                lost.addToRear(s);
                decision.getLostSurvivors().addToRear(s);
            }
        }
        completedTurns++;

        // passo 5: eventos de perigo agendados para este turno
        lastTurnEvents = processEvents(turn);
        decision.setEvents(lastTurnEvents);

        decision.setStateAfter(current, timeRemaining);
        decisions.addToRear(decision);
        lastDecision = decision;

        // passo 6: fim de jogo
        checkEndOfGame();

        if (observer != null) {
            observer.onTurnEnd(this);
        }
    }

    /**
     * Processa, pela ordem da fila, todos os eventos agendados até ao turno
     * indicado.
     *
     * @param turn o turno que terminou
     * @return resultados dos eventos processados
     */
    private ArrayUnorderedList<EventOutcome> processEvents(int turn) {
        ArrayUnorderedList<EventOutcome> outcomes = new ArrayUnorderedList<>();
        try {
            while (!eventQueue.isEmpty() && eventQueue.first().getTurn() <= turn) {
                EventOutcome outcome = applyEvent(eventQueue.dequeue(), turn);
                outcomes.addToRear(outcome);
                processedEvents.addToRear(outcome);
                if (outcome.isSuffered()) {
                    sufferedEvents.addToRear(outcome);
                }
            }
        } catch (EmptyCollectionException ex) {
            // impossível: verificado com isEmpty()
        }
        return outcomes;
    }

    /**
     * Aplica um evento ao mapa. É ignorado se o caminho que refere já não
     * existir (BLOQUEAR/AUMENTAR_CUSTO sobre caminho inexistente ou
     * bloqueado) ou se já existir (CRIAR_CAMINHO).
     *
     * @param event o evento
     * @param turn o turno atual
     * @return o resultado
     */
    private EventOutcome applyEvent(HazardEvent event, int turn) {
        Location a = map.getLocation(event.getOriginId());
        Location b = map.getLocation(event.getDestinationId());
        String names = (a == null ? event.getOriginId() : a.getName()) + " - "
                + (b == null ? event.getDestinationId() : b.getName());
        if (a == null || b == null) {
            return new EventOutcome(event, turn, false, false, "Evento ignorado: local inexistente (" + names + ")");
        }

        switch (event.getType()) {
            case BLOCK: {
                Trail trail = map.findActiveTrail(a, b);
                if (trail == null) {
                    return new EventOutcome(event, turn, false, false,
                            "Bloqueio ignorado: o caminho " + names + " já não existe");
                }
                map.blockTrail(trail);
                boolean suffered = trail.touches(current);
                return new EventOutcome(event, turn, true, suffered,
                        "A lava bloqueou o caminho " + names + (suffered ? " (sofrido!)" : ""));
            }
            case INCREASE_COST: {
                Trail trail = map.findActiveTrail(a, b);
                if (trail == null) {
                    return new EventOutcome(event, turn, false, false,
                            "Aumento ignorado: o caminho " + names + " já não existe");
                }
                int oldCost = trail.getCost();
                int newCost = (oldCost * (100 + event.getPercentage()) + 99) / 100;
                map.setTrailCost(trail, newCost);
                boolean suffered = trail.touches(current);
                return new EventOutcome(event, turn, true, suffered,
                        "O custo de " + names + " subiu " + event.getPercentage() + "%: " + oldCost + " -> "
                        + newCost + (suffered ? " (sofrido!)" : ""));
            }
            case CREATE_TRAIL: {
                if (map.findTrail(a, b) != null) {
                    return new EventOutcome(event, turn, false, false,
                            "Novo caminho ignorado: já existe ligação " + names);
                }
                map.addTrail(a, b, event.getCost(), true);
                if (a.isVisited()) {
                    b.markKnown();
                }
                if (b.isVisited()) {
                    a.markKnown();
                }
                return new EventOutcome(event, turn, true, false,
                        "Um desabamento abriu um caminho novo " + names + " (custo " + event.getCost() + ")");
            }
            default:
                return new EventOutcome(event, turn, false, false, "Evento desconhecido");
        }
    }

    /**
     * Passo 6: verifica vitória ou derrota.
     */
    private void checkEndOfGame() {
        if (current.equals(map.getExtraction())) {
            status = GameStatus.VICTORY;
            endReason = "Chegou ao ponto de extração.";
        } else if (timeRemaining <= 0) {
            status = GameStatus.DEFEAT;
            endReason = "O tempo esgotou-se antes de chegar ao ponto de extração.";
        } else if (isTrapped()) {
            status = GameStatus.DEFEAT;
            endReason = "Ficou sem saída: nenhum movimento possível com o tempo restante, "
                    + "sem recursos e sem eventos futuros que possam mudar o mapa.";
        }
    }

    /**
     * Regra do grupo para evitar partidas sem fim: o jogador fica "sem saída"
     * se não houver movimento que possa pagar, não tiver nenhum recurso
     * utilizável (no topo da pilha) nem recursos no local, não houver
     * sobrevivente que possa resgatar no local e já não houver eventos
     * futuros.
     *
     * @return true se o jogador não puder fazer mais nada de útil
     */
    private boolean isTrapped() {
        if (!eventQueue.isEmpty() || !current.getResources().isEmpty()) {
            return false;
        }
        Resource top = peekInventory();
        if (top != null && canUse(top)) {
            return false;
        }
        if (current.hasAvailableSurvivors() && rules.getRescueCost() <= timeRemaining) {
            return false;
        }
        for (Trail t : map.getActiveTrailsFrom(current)) {
            if (getEffectiveMoveCost(t) <= timeRemaining) {
                return false;
            }
        }
        return true;
    }

    /**
     * Indica se o recurso teria efeito se fosse usado agora.
     *
     * @param resource o recurso
     * @return true se puder ser usado
     */
    public boolean canUse(Resource resource) {
        switch (resource.getType()) {
            case CORDA:
                return !ropeActive;
            case KIT_MEDICO:
                return current.hasAvailableSurvivors();
            default:
                return true;
        }
    }

    /**
     * Marca o local como visitado, torna conhecidos os vizinhos e, na primeira
     * visita, regista o custo até à extração na min-heap de visitados.
     *
     * @param location o local
     */
    private void visit(Location location) {
        boolean firstVisit = !location.isVisited();
        location.markVisited();
        Iterator<Location> it = map.iteratorNeighbors(location);
        while (it.hasNext()) {
            it.next().markKnown();
        }
        if (firstVisit) {
            visitOrder.addToRear(location);
            double dist = map.getNetwork().shortestPathWeight(location, map.getExtraction());
            if (dist != Double.POSITIVE_INFINITY) {
                visitedHeap.addElement(new VisitedEntry(location, (int) dist, sequence++));
            }
        }
    }

    // ==================================================================
    // Consultas
    // ==================================================================
    /**
     * Sobrevivente disponível com menos turnos restantes (O(1) amortizado:
     * descarta do topo as entradas desatualizadas).
     *
     * @return o sobrevivente mais urgente, ou null se não houver nenhum
     */
    public Survivor getMostUrgentSurvivor() {
        try {
            while (!urgencyHeap.isEmpty()) {
                UrgencyEntry top = urgencyHeap.findMin();
                if (top.isValid(completedTurns)) {
                    return top.getSurvivor();
                }
                urgencyHeap.removeMin();
            }
        } catch (EmptyCollectionException ex) {
            // impossível: verificado com isEmpty()
        }
        return null;
    }

    /**
     * Local visitado mais próximo da extração (custo calculado na visita).
     * O(1): é a raiz da min-heap.
     *
     * @return a entrada, ou null se nenhum visitado tiver caminho até à
     * extração
     */
    public VisitedEntry getClosestVisitedToExtraction() {
        return visitedHeap.findMin();
    }

    /**
     * Calcula o caminho de menor custo entre a posição atual e um local,
     * sobre o mapa <b>atual</b> (é sempre recalculado, por isso reflete os
     * eventos já ocorridos).
     *
     * @param target o destino
     * @param knownOnly true para usar apenas locais conhecidos pelo jogador
     * @return a rota, ou null se não houver caminho
     */
    public RouteInfo findRoute(Location target, boolean knownOnly) {
        return findRoute(current, target, knownOnly);
    }

    /**
     * Calcula o caminho de menor custo entre dois locais sobre o mapa atual.
     *
     * @param from origem
     * @param target destino
     * @param knownOnly true para usar apenas locais conhecidos pelo jogador
     * @return a rota, ou null se não houver caminho
     */
    public RouteInfo findRoute(Location from, Location target, boolean knownOnly) {
        if (from == null || target == null) {
            return null;
        }
        Iterator<Location> it = knownOnly
                ? map.getNetwork().iteratorShortestPath(from, target, Location::isKnown)
                : map.getNetwork().iteratorShortestPath(from, target);
        ArrayUnorderedList<Location> path = new ArrayUnorderedList<>();
        int cost = 0;
        Location previous = null;
        while (it.hasNext()) {
            Location l = it.next();
            if (previous != null) {
                cost += (int) map.getNetwork().getEdgeWeight(previous, l);
            }
            path.addToRear(l);
            previous = l;
        }
        return path.isEmpty() ? null : new RouteInfo(path, cost);
    }

    /**
     * Custo que um movimento pelo caminho teria agora (com corda, se ativa).
     *
     * @param trail o caminho
     * @return o custo efetivo
     */
    public int getEffectiveMoveCost(Trail trail) {
        return ropeActive ? rules.applyRopeDiscount(trail.getCost()) : trail.getCost();
    }

    /**
     * Descreve os locais conhecidos e os caminhos entre eles, com o custo
     * atual.
     *
     * @return texto multi-linha
     */
    public String describeKnownMap() {
        StringBuilder sb = new StringBuilder("Locais conhecidos:\n");
        for (Location l : map.getLocations()) {
            if (!l.isKnown()) {
                continue;
            }
            sb.append("  - ").append(l.getName()).append(" [").append(l.getKnowledgeState()).append(']');
            if (l.equals(current)) {
                sb.append(" <- está aqui");
            }
            if (l.equals(map.getExtraction())) {
                sb.append(" (EXTRAÇÃO)");
            }
            for (Survivor s : l.getSurvivors()) {
                if (s.isAvailable()) {
                    sb.append("\n      sobrevivente: ").append(s.getName()).append(" (valor ")
                            .append(s.getValue()).append(", ").append(s.getTurnsRemaining()).append(" turnos)");
                }
            }
            for (Resource r : l.getResources()) {
                sb.append("\n      recurso: ").append(r.getDescription());
            }
            sb.append('\n');
        }
        sb.append("Caminhos conhecidos:\n");
        for (Trail t : map.getTrails()) {
            if (t.getOrigin().isKnown() && t.getDestination().isKnown()) {
                sb.append("  - ").append(t.getOrigin().getName()).append(" <-> ")
                        .append(t.getDestination().getName()).append(": ");
                sb.append(t.isActive() ? "custo " + t.getCost() : "BLOQUEADO").append('\n');
            }
        }
        return sb.toString();
    }

    /**
     * @return lista dos locais conhecidos (visitados e adjacentes)
     */
    public ArrayUnorderedList<Location> getKnownLocations() {
        ArrayUnorderedList<Location> result = new ArrayUnorderedList<>();
        for (Location l : map.getLocations()) {
            if (l.isKnown()) {
                result.addToRear(l);
            }
        }
        return result;
    }

    /**
     * Pontuação final = valor dos sobreviventes resgatados + valor dos recursos
     * não usados − penalizações por eventos sofridos.
     *
     * @return a pontuação final (se a partida terminasse agora)
     */
    public int getFinalScore() {
        return rescuedScore + getUnusedResourcesScore() - getPenaltyScore();
    }

    /**
     * @return pontos dos recursos ainda na posse do jogador
     */
    public int getUnusedResourcesScore() {
        return inventory.size() * rules.getUnusedResourceValue();
    }

    /**
     * @return pontos perdidos por eventos sofridos
     */
    public int getPenaltyScore() {
        return sufferedEvents.size() * rules.getEventPenalty();
    }

    /**
     * @return o recurso que seria usado a seguir (topo da pilha), ou null
     */
    public Resource peekInventory() {
        try {
            return inventory.isEmpty() ? null : inventory.peek();
        } catch (EmptyCollectionException ex) {
            return null;
        }
    }

    // ==================================================================
    // Getters
    // ==================================================================
    /**
     * @return o mapa
     */
    public GameMap getMap() {
        return map;
    }

    /**
     * @return as regras
     */
    public GameRules getRules() {
        return rules;
    }

    /**
     * @return o local atual do jogador
     */
    public Location getCurrentLocation() {
        return current;
    }

    /**
     * @return o tempo restante
     */
    public int getTimeRemaining() {
        return timeRemaining;
    }

    /**
     * @return a soma dos valores dos sobreviventes resgatados
     */
    public int getRescuedScore() {
        return rescuedScore;
    }

    /**
     * @return o número do turno que está a ser jogado
     */
    public int getCurrentTurn() {
        return completedTurns + 1;
    }

    /**
     * @return o número de turnos já completos
     */
    public int getCompletedTurns() {
        return completedTurns;
    }

    /**
     * @return true se a corda estiver ativa para o próximo movimento
     */
    public boolean isRopeActive() {
        return ropeActive;
    }

    /**
     * @return a pilha de recursos do jogador (iterável do topo para a base)
     */
    public LinkedStack<Resource> getInventory() {
        return inventory;
    }

    /**
     * @return true se houver um movimento por confirmar
     */
    public boolean hasPendingMove() {
        return !pendingMoves.isEmpty();
    }

    /**
     * @return o estado da partida
     */
    public GameStatus getStatus() {
        return status;
    }

    /**
     * @return true se a partida terminou
     */
    public boolean isOver() {
        return status != GameStatus.IN_PROGRESS;
    }

    /**
     * @return o motivo do fim da partida
     */
    public String getEndReason() {
        return endReason;
    }

    /**
     * @return histórico cronológico de decisões
     */
    public ArrayUnorderedList<Decision> getDecisions() {
        return decisions;
    }

    /**
     * @return a última decisão (ou null no turno 0)
     */
    public Decision getLastDecision() {
        return lastDecision;
    }

    /**
     * @return eventos processados no último turno
     */
    public ArrayUnorderedList<EventOutcome> getLastTurnEvents() {
        return lastTurnEvents;
    }

    /**
     * @return todos os eventos processados
     */
    public ArrayUnorderedList<EventOutcome> getProcessedEvents() {
        return processedEvents;
    }

    /**
     * @return eventos sofridos pelo jogador
     */
    public ArrayUnorderedList<EventOutcome> getSufferedEvents() {
        return sufferedEvents;
    }

    /**
     * @return recursos usados
     */
    public ArrayUnorderedList<UsedResource> getUsedResources() {
        return usedResources;
    }

    /**
     * @return sobreviventes resgatados, pela ordem do resgate
     */
    public ArrayUnorderedList<Survivor> getRescued() {
        return rescued;
    }

    /**
     * @return sobreviventes perdidos
     */
    public ArrayUnorderedList<Survivor> getLost() {
        return lost;
    }

    /**
     * @return todos os sobreviventes do mapa
     */
    public ArrayUnorderedList<Survivor> getAllSurvivors() {
        return allSurvivors;
    }

    /**
     * @return locais visitados, pela ordem da primeira visita
     */
    public ArrayUnorderedList<Location> getVisitOrder() {
        return visitOrder;
    }

    /**
     * @return número de eventos ainda por processar
     */
    public int getPendingEventsCount() {
        return eventQueue.size();
    }
}
