package pt.ipp.estg.model;

/**
 * Evento de perigo agendado (definido no ficheiro do mapa).
 *
 * <p>
 * Cada evento atua sobre o caminho entre {@code originId} e
 * {@code destinationId}, no fim do turno {@code turn}:</p>
 * <ul>
 * <li>{@link Type#BLOCK} — bloqueia o caminho permanentemente;</li>
 * <li>{@link Type#INCREASE_COST} — aumenta o custo em {@code percentage}%
 * (arredondado para cima);</li>
 * <li>{@link Type#CREATE_TRAIL} — cria um caminho novo com custo
 * {@code cost}.</li>
 * </ul>
 */
public class HazardEvent {

    /**
     * Tipo de evento.
     */
    public enum Type {
        /**
         * Bloquear um caminho.
         */
        BLOCK("BLOQUEAR"),
        /**
         * Aumentar o custo de um caminho.
         */
        INCREASE_COST("AUMENTAR_CUSTO"),
        /**
         * Criar um caminho novo.
         */
        CREATE_TRAIL("CRIAR_CAMINHO");

        private final String jsonName;

        Type(String jsonName) {
            this.jsonName = jsonName;
        }

        /**
         * @return o nome usado no JSON
         */
        public String getJsonName() {
            return jsonName;
        }

        /**
         * Converte o nome do JSON no tipo.
         *
         * @param name ex.: "BLOQUEAR"
         * @return o tipo, ou null se não existir
         */
        public static Type fromJsonName(String name) {
            for (Type t : values()) {
                if (t.jsonName.equalsIgnoreCase(name)) {
                    return t;
                }
            }
            return null;
        }
    }

    private final int turn;
    private final Type type;
    private final String originId;
    private final String destinationId;
    private final int percentage;
    private final int cost;

    /**
     * Cria um evento.
     *
     * @param turn turno em que ocorre (a partir de 1)
     * @param type tipo
     * @param originId id do local de origem
     * @param destinationId id do local de destino
     * @param percentage percentagem de aumento (só para INCREASE_COST)
     * @param cost custo do novo caminho (só para CREATE_TRAIL)
     */
    public HazardEvent(int turn, Type type, String originId, String destinationId, int percentage, int cost) {
        this.turn = turn;
        this.type = type;
        this.originId = originId;
        this.destinationId = destinationId;
        this.percentage = percentage;
        this.cost = cost;
    }

    /**
     * @return o turno em que ocorre
     */
    public int getTurn() {
        return turn;
    }

    /**
     * @return o tipo
     */
    public Type getType() {
        return type;
    }

    /**
     * @return id do local de origem
     */
    public String getOriginId() {
        return originId;
    }

    /**
     * @return id do local de destino
     */
    public String getDestinationId() {
        return destinationId;
    }

    /**
     * @return a percentagem de aumento
     */
    public int getPercentage() {
        return percentage;
    }

    /**
     * @return o custo do novo caminho
     */
    public int getCost() {
        return cost;
    }

    /**
     * Indica se o evento envolve o local indicado.
     *
     * @param locationId id do local
     * @return true se for origem ou destino
     */
    public boolean involves(String locationId) {
        return originId.equals(locationId) || destinationId.equals(locationId);
    }

    @Override
    public String toString() {
        String base = "Turno " + turn + ": " + type.getJsonName() + " " + originId + " - " + destinationId;
        if (type == Type.INCREASE_COST) {
            return base + " (+" + percentage + "%)";
        }
        if (type == Type.CREATE_TRAIL) {
            return base + " (custo " + cost + ")";
        }
        return base;
    }
}
