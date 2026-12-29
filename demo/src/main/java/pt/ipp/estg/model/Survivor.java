package pt.ipp.estg.model;

/**
 * Sobrevivente à espera de resgate.
 *
 * <p>
 * A <b>urgência</b> é o número de turnos que ainda pode esperar
 * ({@link #getTurnsRemaining()}): quanto menor, mais urgente. Diminui uma
 * unidade no fim de cada turno; ao chegar a zero o sobrevivente fica
 * {@link Status#LOST perdido}.</p>
 */
public class Survivor {

    /**
     * Estado do sobrevivente.
     */
    public enum Status {
        /**
         * Ainda pode ser resgatado.
         */
        AVAILABLE("DISPONIVEL"),
        /**
         * Já foi resgatado.
         */
        RESCUED("RESGATADO"),
        /**
         * Perdido (a urgência chegou a zero).
         */
        LOST("PERDIDO");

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

    private final String id;
    private final String name;
    private final Location location;
    private final int value;
    private final int initialUrgency;
    private int turnsRemaining;
    private Status status;
    private int rescueTurn;

    /**
     * Cria um sobrevivente disponível.
     *
     * @param id identificador único
     * @param name nome (se vazio, usa o id)
     * @param location local onde se encontra
     * @param urgency urgência inicial, em turnos (maior que zero)
     * @param value pontos que vale se for resgatado (não negativo)
     */
    public Survivor(String id, String name, Location location, int urgency, int value) {
        if (urgency <= 0) {
            throw new IllegalArgumentException("A urgência tem de ser maior que zero");
        }
        if (value < 0) {
            throw new IllegalArgumentException("O valor não pode ser negativo");
        }
        this.id = id;
        this.name = (name == null || name.isEmpty()) ? id : name;
        this.location = location;
        this.initialUrgency = urgency;
        this.turnsRemaining = urgency;
        this.value = value;
        this.status = Status.AVAILABLE;
        this.rescueTurn = -1;
    }

    /**
     * @return o identificador
     */
    public String getId() {
        return id;
    }

    /**
     * @return o nome
     */
    public String getName() {
        return name;
    }

    /**
     * @return o local onde se encontra
     */
    public Location getLocation() {
        return location;
    }

    /**
     * @return o valor em pontos
     */
    public int getValue() {
        return value;
    }

    /**
     * @return a urgência inicial (definida no mapa)
     */
    public int getInitialUrgency() {
        return initialUrgency;
    }

    /**
     * @return os turnos que ainda pode esperar
     */
    public int getTurnsRemaining() {
        return turnsRemaining;
    }

    /**
     * @return o estado
     */
    public Status getStatus() {
        return status;
    }

    /**
     * @return true se ainda puder ser resgatado
     */
    public boolean isAvailable() {
        return status == Status.AVAILABLE && turnsRemaining > 0;
    }

    /**
     * @return o turno em que foi resgatado, ou -1
     */
    public int getRescueTurn() {
        return rescueTurn;
    }

    /**
     * Passa um turno: a urgência diminui uma unidade. Se chegar a zero, o
     * sobrevivente fica perdido.
     *
     * @return true se o sobrevivente ficou perdido neste turno
     */
    public boolean decreaseUrgency() {
        if (status != Status.AVAILABLE) {
            return false;
        }
        turnsRemaining--;
        if (turnsRemaining <= 0) {
            turnsRemaining = 0;
            status = Status.LOST;
            return true;
        }
        return false;
    }

    /**
     * Aumenta a urgência (efeito do kit médico).
     *
     * @param turns número de turnos a acrescentar
     */
    public void extendUrgency(int turns) {
        if (status == Status.AVAILABLE) {
            turnsRemaining += turns;
        }
    }

    /**
     * Marca o sobrevivente como resgatado.
     *
     * @param turn turno do resgate
     */
    public void rescue(int turn) {
        if (!isAvailable()) {
            throw new IllegalStateException("O sobrevivente não está disponível");
        }
        status = Status.RESCUED;
        rescueTurn = turn;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Survivor)) {
            return false;
        }
        return id.equals(((Survivor) obj).id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return name + " (" + location.getName() + ", valor " + value + ", "
                + (status == Status.AVAILABLE ? turnsRemaining + " turnos" : status.getJsonName()) + ")";
    }
}
