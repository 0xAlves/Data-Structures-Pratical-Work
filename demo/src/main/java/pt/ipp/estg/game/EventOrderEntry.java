package pt.ipp.estg.game;

import pt.ipp.estg.model.HazardEvent;

/**
 * Entrada usada para ordenar os eventos por turno (com uma min-heap) antes de
 * os colocar na fila. Eventos do mesmo turno mantêm a ordem do ficheiro.
 */
final class EventOrderEntry implements Comparable<EventOrderEntry> {

    private final HazardEvent event;
    private final int order;

    EventOrderEntry(HazardEvent event, int order) {
        this.event = event;
        this.order = order;
    }

    HazardEvent getEvent() {
        return event;
    }

    @Override
    public int compareTo(EventOrderEntry other) {
        if (event.getTurn() != other.event.getTurn()) {
            return Integer.compare(event.getTurn(), other.event.getTurn());
        }
        return Integer.compare(order, other.order);
    }
}
