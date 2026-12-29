package pt.ipp.estg.game;

import pt.ipp.estg.model.Location;

/**
 * Registo de um movimento ainda não confirmado, guardado na pilha de
 * "desfazer". Contém o necessário para repor o estado anterior sem custo.
 */
public final class MoveRecord {

    private final Location from;
    private final Location to;
    private final int cost;
    private final boolean ropeWasActive;

    /**
     * Cria o registo.
     *
     * @param from local de onde partiu
     * @param to local para onde foi
     * @param cost tempo pago
     * @param ropeWasActive se a corda estava ativa (e foi consumida)
     */
    public MoveRecord(Location from, Location to, int cost, boolean ropeWasActive) {
        this.from = from;
        this.to = to;
        this.cost = cost;
        this.ropeWasActive = ropeWasActive;
    }

    /**
     * @return local de partida
     */
    public Location getFrom() {
        return from;
    }

    /**
     * @return local de chegada
     */
    public Location getTo() {
        return to;
    }

    /**
     * @return tempo pago
     */
    public int getCost() {
        return cost;
    }

    /**
     * @return true se a corda foi usada neste movimento
     */
    public boolean wasRopeActive() {
        return ropeWasActive;
    }
}
