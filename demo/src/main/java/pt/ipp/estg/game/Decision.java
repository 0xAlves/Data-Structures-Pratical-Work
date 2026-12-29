package pt.ipp.estg.game;

import datastructures.implementations.lists.ArrayUnorderedList;
import pt.ipp.estg.model.Location;
import pt.ipp.estg.model.Resource;
import pt.ipp.estg.model.Survivor;

/**
 * Decisão tomada pelo jogador num turno (uma entrada do histórico
 * cronológico usado no relatório final).
 */
public final class Decision {

    private final int turn;
    private final ActionType type;
    private final String description;
    private final int cost;
    private Location origin;
    private Location destination;
    private Survivor survivor;
    private Resource resource;
    private Location locationAfter;
    private int timeAfter;
    private ArrayUnorderedList<EventOutcome> events = new ArrayUnorderedList<>();
    private final ArrayUnorderedList<Survivor> lostSurvivors = new ArrayUnorderedList<>();

    /**
     * Cria a decisão.
     *
     * @param turn turno
     * @param type tipo de ação
     * @param description descrição legível (ex.: "Mover: Praia -&gt; Vila")
     * @param cost tempo gasto pela ação
     */
    public Decision(int turn, ActionType type, String description, int cost) {
        this.turn = turn;
        this.type = type;
        this.description = description;
        this.cost = cost;
    }

    /**
     * @return o turno
     */
    public int getTurn() {
        return turn;
    }

    /**
     * @return o tipo de ação
     */
    public ActionType getType() {
        return type;
    }

    /**
     * @return a descrição
     */
    public String getDescription() {
        return description;
    }

    /**
     * @return o tempo gasto
     */
    public int getCost() {
        return cost;
    }

    /**
     * @return origem do movimento (ou null)
     */
    public Location getOrigin() {
        return origin;
    }

    /**
     * @return destino do movimento (ou null)
     */
    public Location getDestination() {
        return destination;
    }

    /**
     * Define origem e destino (movimentos).
     *
     * @param origin origem
     * @param destination destino
     */
    void setMove(Location origin, Location destination) {
        this.origin = origin;
        this.destination = destination;
    }

    /**
     * @return o sobrevivente envolvido (ou null)
     */
    public Survivor getSurvivor() {
        return survivor;
    }

    /**
     * @param survivor sobrevivente envolvido
     */
    void setSurvivor(Survivor survivor) {
        this.survivor = survivor;
    }

    /**
     * @return o recurso envolvido (ou null)
     */
    public Resource getResource() {
        return resource;
    }

    /**
     * @param resource recurso envolvido
     */
    void setResource(Resource resource) {
        this.resource = resource;
    }

    /**
     * @return local do jogador no fim do turno
     */
    public Location getLocationAfter() {
        return locationAfter;
    }

    /**
     * @return tempo restante no fim do turno
     */
    public int getTimeAfter() {
        return timeAfter;
    }

    /**
     * Regista o estado no fim do turno.
     *
     * @param location local do jogador
     * @param time tempo restante
     */
    void setStateAfter(Location location, int time) {
        this.locationAfter = location;
        this.timeAfter = time;
    }

    /**
     * @return eventos processados no fim deste turno
     */
    public ArrayUnorderedList<EventOutcome> getEvents() {
        return events;
    }

    /**
     * @param events eventos processados no fim deste turno
     */
    void setEvents(ArrayUnorderedList<EventOutcome> events) {
        this.events = events;
    }

    /**
     * @return sobreviventes perdidos no fim deste turno
     */
    public ArrayUnorderedList<Survivor> getLostSurvivors() {
        return lostSurvivors;
    }

    @Override
    public String toString() {
        return "Turno " + turn + ": " + description + " | tempo restante " + timeAfter;
    }
}
