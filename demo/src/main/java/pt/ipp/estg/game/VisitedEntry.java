package pt.ipp.estg.game;

import pt.ipp.estg.model.Location;

/**
 * Entrada da min-heap dos locais visitados, ordenada pelo custo do caminho de
 * menor custo até à extração <b>calculado no momento da visita</b>.
 */
public final class VisitedEntry implements Comparable<VisitedEntry> {

    private final Location location;
    private final int cost;
    private final int order;

    /**
     * Cria a entrada.
     *
     * @param location o local visitado
     * @param cost custo até à extração no momento da visita
     * @param order ordem de visita (desempate)
     */
    public VisitedEntry(Location location, int cost, int order) {
        this.location = location;
        this.cost = cost;
        this.order = order;
    }

    /**
     * @return o local
     */
    public Location getLocation() {
        return location;
    }

    /**
     * @return o custo registado na visita
     */
    public int getCost() {
        return cost;
    }

    @Override
    public int compareTo(VisitedEntry other) {
        if (cost != other.cost) {
            return Integer.compare(cost, other.cost);
        }
        return Integer.compare(order, other.order);
    }

    @Override
    public String toString() {
        return location.getName() + " (custo " + cost + ")";
    }
}
