package pt.ipp.estg.game;

import datastructures.implementations.lists.ArrayUnorderedList;
import pt.ipp.estg.model.Location;

/**
 * Caminho de menor custo calculado: sequência de locais e custo total.
 */
public final class RouteInfo {

    private final ArrayUnorderedList<Location> path;
    private final int cost;

    /**
     * Cria a rota.
     *
     * @param path locais do caminho (o primeiro é a origem)
     * @param cost custo total atual
     */
    public RouteInfo(ArrayUnorderedList<Location> path, int cost) {
        this.path = path;
        this.cost = cost;
    }

    /**
     * @return os locais do caminho, da origem ao destino
     */
    public ArrayUnorderedList<Location> getPath() {
        return path;
    }

    /**
     * @return o custo total
     */
    public int getCost() {
        return cost;
    }

    /**
     * @return número de movimentos (arestas) do caminho
     */
    public int getSteps() {
        return path.size() - 1;
    }

    /**
     * Devolve o local seguinte à origem (o próximo passo).
     *
     * @return o próximo local, ou null se o caminho só tiver a origem
     */
    public Location getNextStep() {
        int i = 0;
        for (Location l : path) {
            if (i++ == 1) {
                return l;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Location l : path) {
            if (sb.length() > 0) {
                sb.append(" -> ");
            }
            sb.append(l.getName());
        }
        return sb + " (custo " + cost + ")";
    }
}
