package pt.ipp.estg.model;

/**
 * Caminho (aresta) bidirecional entre dois locais, com o custo em tempo
 * <b>atual</b>.
 *
 * <p>
 * Os caminhos bloqueados não são apagados: continuam aqui com estado
 * {@link Status#BLOCKED} (para o relatório e o visualizador), mas são
 * retirados da rede usada no cálculo de caminhos.</p>
 */
public class Trail {

    /**
     * Estado do caminho.
     */
    public enum Status {
        /**
         * Pode ser percorrido.
         */
        ACTIVE("ATIVO"),
        /**
         * Bloqueado permanentemente pela lava.
         */
        BLOCKED("BLOQUEADO");

        private final String jsonName;

        Status(String jsonName) {
            this.jsonName = jsonName;
        }

        /**
         * @return o nome usado no JSON
         */
        public String getJsonName() {
            return jsonName;
        }
    }

    private final Location origin;
    private final Location destination;
    private final int originalCost;
    private int cost;
    private Status status;
    private final boolean createdByEvent;

    /**
     * Cria um caminho ativo.
     *
     * @param origin um dos extremos
     * @param destination o outro extremo
     * @param cost custo em tempo (maior que zero)
     * @param createdByEvent true se foi criado por um evento de perigo
     */
    public Trail(Location origin, Location destination, int cost, boolean createdByEvent) {
        if (origin == null || destination == null) {
            throw new IllegalArgumentException("Os extremos do caminho são obrigatórios");
        }
        if (origin.equals(destination)) {
            throw new IllegalArgumentException("Um caminho tem de ligar dois locais diferentes");
        }
        if (cost <= 0) {
            throw new IllegalArgumentException("O custo do caminho tem de ser maior que zero");
        }
        this.origin = origin;
        this.destination = destination;
        this.cost = cost;
        this.originalCost = cost;
        this.status = Status.ACTIVE;
        this.createdByEvent = createdByEvent;
    }

    /**
     * @return o local de origem (como foi definido no mapa)
     */
    public Location getOrigin() {
        return origin;
    }

    /**
     * @return o local de destino (como foi definido no mapa)
     */
    public Location getDestination() {
        return destination;
    }

    /**
     * @return o custo atual
     */
    public int getCost() {
        return cost;
    }

    /**
     * @param cost o novo custo (maior que zero)
     */
    public void setCost(int cost) {
        if (cost <= 0) {
            throw new IllegalArgumentException("O custo do caminho tem de ser maior que zero");
        }
        this.cost = cost;
    }

    /**
     * @return o custo no mapa original (ou na criação)
     */
    public int getOriginalCost() {
        return originalCost;
    }

    /**
     * @return o estado
     */
    public Status getStatus() {
        return status;
    }

    /**
     * @return true se o caminho estiver ativo
     */
    public boolean isActive() {
        return status == Status.ACTIVE;
    }

    /**
     * Bloqueia o caminho permanentemente.
     */
    public void block() {
        this.status = Status.BLOCKED;
    }

    /**
     * @return true se o caminho não existia no mapa original
     */
    public boolean isCreatedByEvent() {
        return createdByEvent;
    }

    /**
     * Indica se o caminho liga os dois locais (em qualquer sentido).
     *
     * @param a um local
     * @param b outro local
     * @return true se ligar a e b
     */
    public boolean connects(Location a, Location b) {
        return (origin.equals(a) && destination.equals(b)) || (origin.equals(b) && destination.equals(a));
    }

    /**
     * Indica se o local é um dos extremos do caminho.
     *
     * @param location o local
     * @return true se for extremo
     */
    public boolean touches(Location location) {
        return origin.equals(location) || destination.equals(location);
    }

    /**
     * Devolve o extremo oposto ao local indicado.
     *
     * @param from um dos extremos
     * @return o outro extremo
     */
    public Location getOther(Location from) {
        return origin.equals(from) ? destination : origin;
    }

    @Override
    public String toString() {
        return origin.getName() + " <-> " + destination.getName() + " (custo " + cost
                + (isActive() ? "" : ", BLOQUEADO") + ")";
    }
}
