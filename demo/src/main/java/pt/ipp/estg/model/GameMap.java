package pt.ipp.estg.model;

import datastructures.exceptions.ElementNotFoundException;
import datastructures.exceptions.EmptyCollectionException;
import datastructures.implementations.graph.Network;
import datastructures.implementations.lists.ArrayUnorderedList;
import java.util.Iterator;

/**
 * Mapa da ilha.
 *
 * <p>
 * O mapa é representado por uma <b>rede</b> ({@link Network}, grafo pesado
 * não dirigido com matriz de adjacência) cujos vértices são os locais e cujos
 * pesos são os custos <i>atuais</i> dos caminhos <i>ativos</i>. Os caminhos
 * bloqueados são retirados da rede (deixam de contar para o cálculo de
 * caminhos), mas continuam na lista {@link #getTrails()} com o estado
 * BLOQUEADO, para relatórios e visualização.</p>
 *
 * <p>
 * Inclui ainda o ponto de partida, o ponto de extração, o tempo inicial, as
 * regras numéricas e a sequência de eventos de perigo.</p>
 */
public class GameMap {

    private String name;
    private int initialTime;
    private Location start;
    private Location extraction;
    private GameRules rules;
    private final Network<Location> network;
    private final ArrayUnorderedList<Location> locations;
    private final ArrayUnorderedList<Trail> trails;
    private final ArrayUnorderedList<HazardEvent> events;

    /**
     * Cria um mapa vazio.
     *
     * @param name nome do mapa
     * @param initialTime orçamento de tempo inicial
     */
    public GameMap(String name, int initialTime) {
        this.name = name == null ? "" : name;
        this.initialTime = initialTime;
        this.rules = new GameRules();
        this.network = new Network<>();
        this.locations = new ArrayUnorderedList<>();
        this.trails = new ArrayUnorderedList<>();
        this.events = new ArrayUnorderedList<>();
    }

    // ------------------------------------------------------------------
    // Propriedades gerais
    // ------------------------------------------------------------------
    /**
     * @return o nome do mapa
     */
    public String getName() {
        return name;
    }

    /**
     * @param name o novo nome
     */
    public void setName(String name) {
        this.name = name == null ? "" : name;
    }

    /**
     * @return o tempo inicial
     */
    public int getInitialTime() {
        return initialTime;
    }

    /**
     * @param initialTime o tempo inicial
     */
    public void setInitialTime(int initialTime) {
        this.initialTime = initialTime;
    }

    /**
     * @return o local de partida (pode ser null num mapa em construção)
     */
    public Location getStart() {
        return start;
    }

    /**
     * @param start o local de partida (tem de pertencer ao mapa)
     */
    public void setStart(Location start) {
        requireLocation(start);
        this.start = start;
    }

    /**
     * @return o ponto de extração (pode ser null num mapa em construção)
     */
    public Location getExtraction() {
        return extraction;
    }

    /**
     * @param extraction o ponto de extração (tem de pertencer ao mapa)
     */
    public void setExtraction(Location extraction) {
        requireLocation(extraction);
        this.extraction = extraction;
    }

    /**
     * @return as regras numéricas
     */
    public GameRules getRules() {
        return rules;
    }

    /**
     * @param rules as regras numéricas
     */
    public void setRules(GameRules rules) {
        this.rules = rules == null ? new GameRules() : rules;
    }

    /**
     * @return a rede de locais (apenas caminhos ativos, com o custo atual)
     */
    public Network<Location> getNetwork() {
        return network;
    }

    // ------------------------------------------------------------------
    // Locais
    // ------------------------------------------------------------------
    /**
     * @return todos os locais
     */
    public ArrayUnorderedList<Location> getLocations() {
        return locations;
    }

    /**
     * Adiciona um local ao mapa.
     *
     * @param location o local
     * @throws IllegalArgumentException se já existir um local com o mesmo id
     */
    public void addLocation(Location location) {
        if (getLocation(location.getId()) != null) {
            throw new IllegalArgumentException("Já existe um local com o id '" + location.getId() + "'");
        }
        locations.addToRear(location);
        network.addVertex(location);
    }

    /**
     * Procura um local pelo identificador.
     *
     * @param id o identificador
     * @return o local, ou null se não existir
     */
    public Location getLocation(String id) {
        if (id == null) {
            return null;
        }
        for (Location l : locations) {
            if (l.getId().equals(id)) {
                return l;
            }
        }
        return null;
    }

    /**
     * Remove um local e tudo o que dele depende (caminhos e eventos que o
     * referem). Se for a partida ou a extração, essa definição é limpa.
     *
     * @param location o local
     */
    public void removeLocation(Location location) {
        requireLocation(location);

        ArrayUnorderedList<Trail> toRemove = new ArrayUnorderedList<>();
        for (Trail t : trails) {
            if (t.touches(location)) {
                toRemove.addToRear(t);
            }
        }
        for (Trail t : toRemove) {
            removeTrail(t);
        }

        ArrayUnorderedList<HazardEvent> eventsToRemove = new ArrayUnorderedList<>();
        for (HazardEvent e : events) {
            if (e.involves(location.getId())) {
                eventsToRemove.addToRear(e);
            }
        }
        for (HazardEvent e : eventsToRemove) {
            removeEvent(e);
        }

        safeRemove(locations, location);
        network.removeVertex(location);
        if (location.equals(start)) {
            start = null;
        }
        if (location.equals(extraction)) {
            extraction = null;
        }
    }

    private void requireLocation(Location location) {
        if (location == null || getLocation(location.getId()) != location) {
            throw new IllegalArgumentException("O local não pertence a este mapa");
        }
    }

    // ------------------------------------------------------------------
    // Caminhos
    // ------------------------------------------------------------------
    /**
     * @return todos os caminhos (ativos e bloqueados)
     */
    public ArrayUnorderedList<Trail> getTrails() {
        return trails;
    }

    /**
     * Cria um caminho entre dois locais do mapa.
     *
     * @param a um extremo
     * @param b outro extremo
     * @param cost custo (maior que zero)
     * @param createdByEvent true se for criado por um evento
     * @return o caminho criado
     * @throws IllegalArgumentException se já existir caminho entre a e b
     */
    public Trail addTrail(Location a, Location b, int cost, boolean createdByEvent) {
        requireLocation(a);
        requireLocation(b);
        if (findTrail(a, b) != null) {
            throw new IllegalArgumentException("Já existe um caminho entre '" + a.getId() + "' e '" + b.getId() + "'");
        }
        Trail trail = new Trail(a, b, cost, createdByEvent);
        trails.addToRear(trail);
        network.addEdge(a, b, cost);
        return trail;
    }

    /**
     * Procura o caminho entre dois locais (ativo ou bloqueado).
     *
     * @param a um extremo
     * @param b outro extremo
     * @return o caminho ou null
     */
    public Trail findTrail(Location a, Location b) {
        for (Trail t : trails) {
            if (t.connects(a, b)) {
                return t;
            }
        }
        return null;
    }

    /**
     * Procura o caminho <b>ativo</b> entre dois locais.
     *
     * @param a um extremo
     * @param b outro extremo
     * @return o caminho ativo ou null
     */
    public Trail findActiveTrail(Location a, Location b) {
        Trail t = findTrail(a, b);
        return (t != null && t.isActive()) ? t : null;
    }

    /**
     * Bloqueia um caminho: passa a BLOQUEADO e sai da rede.
     *
     * @param trail o caminho
     */
    public void blockTrail(Trail trail) {
        trail.block();
        network.removeEdge(trail.getOrigin(), trail.getDestination());
    }

    /**
     * Altera o custo de um caminho (e o peso na rede, se estiver ativo).
     *
     * @param trail o caminho
     * @param newCost o novo custo
     */
    public void setTrailCost(Trail trail, int newCost) {
        trail.setCost(newCost);
        if (trail.isActive()) {
            network.setEdgeWeight(trail.getOrigin(), trail.getDestination(), newCost);
        }
    }

    /**
     * Remove definitivamente um caminho (usado no editor de mapas).
     *
     * @param trail o caminho
     */
    public void removeTrail(Trail trail) {
        safeRemove(trails, trail);
        network.removeEdge(trail.getOrigin(), trail.getDestination());
    }

    /**
     * Caminhos ativos que saem do local indicado.
     *
     * @param location o local
     * @return lista de caminhos ativos
     */
    public ArrayUnorderedList<Trail> getActiveTrailsFrom(Location location) {
        ArrayUnorderedList<Trail> result = new ArrayUnorderedList<>();
        for (Trail t : trails) {
            if (t.isActive() && t.touches(location)) {
                result.addToRear(t);
            }
        }
        return result;
    }

    /**
     * Vizinhos de um local através de caminhos ativos.
     *
     * @param location o local
     * @return iterador sobre os vizinhos
     */
    public Iterator<Location> iteratorNeighbors(Location location) {
        return network.iteratorAdjacent(location);
    }

    // ------------------------------------------------------------------
    // Eventos
    // ------------------------------------------------------------------
    /**
     * @return a sequência de eventos, pela ordem em que foram definidos
     */
    public ArrayUnorderedList<HazardEvent> getEvents() {
        return events;
    }

    /**
     * Acrescenta um evento à sequência.
     *
     * @param event o evento
     */
    public void addEvent(HazardEvent event) {
        events.addToRear(event);
    }

    /**
     * Remove um evento da sequência.
     *
     * @param event o evento
     */
    public void removeEvent(HazardEvent event) {
        safeRemove(events, event);
    }

    // ------------------------------------------------------------------
    // Sobreviventes e recursos
    // ------------------------------------------------------------------
    /**
     * Lista todos os sobreviventes do mapa.
     *
     * @return lista nova com todos os sobreviventes
     */
    public ArrayUnorderedList<Survivor> getAllSurvivors() {
        ArrayUnorderedList<Survivor> result = new ArrayUnorderedList<>();
        for (Location l : locations) {
            for (Survivor s : l.getSurvivors()) {
                result.addToRear(s);
            }
        }
        return result;
    }

    /**
     * Procura um sobrevivente pelo id.
     *
     * @param id o identificador
     * @return o sobrevivente ou null
     */
    public Survivor findSurvivor(String id) {
        for (Location l : locations) {
            for (Survivor s : l.getSurvivors()) {
                if (s.getId().equals(id)) {
                    return s;
                }
            }
        }
        return null;
    }

    /**
     * Procura um recurso (ainda num local) pelo id.
     *
     * @param id o identificador
     * @return o recurso ou null
     */
    public Resource findResource(String id) {
        for (Location l : locations) {
            for (Resource r : l.getResources()) {
                if (r.getId().equals(id)) {
                    return r;
                }
            }
        }
        return null;
    }

    /**
     * Remove um elemento de uma lista ignorando o caso de não existir.
     */
    private static <E> void safeRemove(ArrayUnorderedList<E> list, E element) {
        try {
            list.remove(element);
        } catch (EmptyCollectionException | ElementNotFoundException ex) {
            // não existia: nada a fazer
        }
    }

    @Override
    public String toString() {
        return name + " (" + locations.size() + " locais, " + trails.size() + " caminhos, "
                + events.size() + " eventos)";
    }
}
