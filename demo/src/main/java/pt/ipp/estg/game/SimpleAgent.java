package pt.ipp.estg.game;

import datastructures.exceptions.EmptyCollectionException;
import datastructures.implementations.tree.ArrayHeap;
import pt.ipp.estg.model.Location;
import pt.ipp.estg.model.Resource;
import pt.ipp.estg.model.ResourceType;
import pt.ipp.estg.model.Survivor;
import pt.ipp.estg.model.Trail;

/**
 * Agente simples do modo simulação. Em cada turno executa <b>uma</b> ação,
 * escolhida por esta ordem de prioridades:
 *
 * <ol>
 * <li><b>Resgatar</b> um sobrevivente do local atual, se depois do resgate
 * ainda houver tempo para chegar à extração.</li>
 * <li><b>Apanhar</b> um recurso do local atual (é grátis e vale pontos no
 * fim).</li>
 * <li>Escolher o <b>alvo</b>: percorre os sobreviventes do mais urgente para o
 * menos urgente (com uma min-heap) e escolhe o primeiro que consegue alcançar
 * antes de ficar perdido e de onde ainda consegue chegar à extração; se nenhum
 * servir, o alvo é a extração.</li>
 * <li><b>Mover</b> um passo pelo caminho de menor custo até ao alvo (e
 * confirmar o movimento).</li>
 * <li>Se não houver tempo para o próximo passo, <b>usar</b> o recurso do topo
 * da pilha (água dá tempo, corda reduz o custo).</li>
 * <li>Caso contrário, <b>consultar</b> (deixa passar o turno à espera de um
 * evento que mude o mapa).</li>
 * </ol>
 *
 * <p>
 * Nota: é um agente de teste, por isso planeia sobre o mapa completo (conhece
 * todos os caminhos), mas move-se sempre um local de cada vez e respeita todas
 * as regras do jogo.</p>
 */
public class SimpleAgent {

    /**
     * Executa uma ação na partida.
     *
     * @param game a partida (em curso)
     * @return descrição do que o agente decidiu fazer
     */
    public String playTurn(Game game) {
        if (game.isOver()) {
            return "A partida já terminou.";
        }
        Location here = game.getCurrentLocation();
        Location extraction = game.getMap().getExtraction();

        // 1. resgatar aqui, se ainda der para chegar à extração depois
        Survivor survivorHere = here.getMostUrgentAvailableSurvivor();
        if (survivorHere != null) {
            int timeAfter = game.getTimeRemaining() - game.getRules().getRescueCost();
            RouteInfo exit = game.findRoute(here, extraction, false);
            if (timeAfter >= 0 && (exit == null || exit.getCost() <= timeAfter)) {
                return describe("Resgatar", game.rescue(survivorHere));
            }
        }

        // 2. apanhar recursos (grátis)
        if (!here.getResources().isEmpty()) {
            return describe("Apanhar recurso", game.pickUp(null));
        }

        // 3. escolher o alvo
        Location target = chooseTarget(game);
        RouteInfo route = game.findRoute(target, false);
        if (route == null && !target.equals(extraction)) {
            route = game.findRoute(extraction, false);
        }

        // 4. mover um passo
        if (route != null && route.getNextStep() != null) {
            Location next = route.getNextStep();
            Trail trail = game.getMap().findActiveTrail(here, next);
            if (trail != null && game.getEffectiveMoveCost(trail) <= game.getTimeRemaining()) {
                ActionResult moved = game.move(next);
                if (moved.isSuccess()) {
                    return describe("Mover", game.confirmMove());
                }
            }
            // 5. sem tempo: tentar um recurso que ajude
            Resource top = game.peekInventory();
            if (top != null && (top.getType() != ResourceType.KIT_MEDICO || here.hasAvailableSurvivors())) {
                ActionResult used = game.useResource();
                if (used.isSuccess()) {
                    return describe("Usar recurso", used);
                }
            }
        }

        // 6. esperar
        ActionResult consulted = game.consult();
        return "Consultar locais conhecidos (à espera que o mapa mude)" + (consulted.isSuccess() ? "" : ": " + consulted.getMessage());
    }

    /**
     * Escolhe o próximo alvo: o sobrevivente mais urgente que seja viável, ou a
     * extração.
     *
     * @param game a partida
     * @return o local alvo
     */
    private Location chooseTarget(Game game) {
        Location here = game.getCurrentLocation();
        Location extraction = game.getMap().getExtraction();

        // heap temporária: sobreviventes disponíveis por urgência
        ArrayHeap<UrgencyEntry> candidates = new ArrayHeap<>();
        int order = 0;
        for (Survivor s : game.getAllSurvivors()) {
            if (s.isAvailable() && !s.getLocation().equals(here)) {
                candidates.addElement(new UrgencyEntry(s, s.getTurnsRemaining(), order++));
            }
        }

        try {
            while (!candidates.isEmpty()) {
                Survivor s = candidates.removeMin().getSurvivor();
                RouteInfo toSurvivor = game.findRoute(s.getLocation(), false);
                if (toSurvivor == null) {
                    continue;
                }
                // chega com urgência > 0? (cada movimento é um turno)
                if (toSurvivor.getSteps() >= s.getTurnsRemaining()) {
                    continue;
                }
                RouteInfo toExit = game.findRoute(s.getLocation(), extraction, false);
                int needed = toSurvivor.getCost() + game.getRules().getRescueCost()
                        + (toExit == null ? 0 : toExit.getCost());
                if (toExit != null && needed <= game.getTimeRemaining()) {
                    return s.getLocation();
                }
            }
        } catch (EmptyCollectionException ex) {
            // impossível: verificado com isEmpty()
        }
        return extraction;
    }

    private static String describe(String action, ActionResult result) {
        return result.isSuccess() ? result.getMessage() : action + " falhou: " + result.getMessage();
    }
}
