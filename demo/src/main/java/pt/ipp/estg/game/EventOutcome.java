package pt.ipp.estg.game;

import pt.ipp.estg.model.HazardEvent;

/**
 * Resultado do processamento de um evento de perigo: se foi aplicado ou
 * ignorado e se foi "sofrido" pelo jogador.
 *
 * <p>
 * Um evento é <b>sofrido</b> quando, ao ocorrer, prejudica (bloqueia ou
 * encarece) um caminho ligado ao local onde o jogador se encontra. A criação de
 * um caminho não é considerada prejuízo, logo nunca é sofrida.</p>
 */
public final class EventOutcome {

    private final HazardEvent event;
    private final int turn;
    private final boolean applied;
    private final boolean suffered;
    private final String description;

    /**
     * Cria o resultado.
     *
     * @param event o evento
     * @param turn turno em que foi processado
     * @param applied true se foi aplicado; false se foi ignorado
     * @param suffered true se foi sofrido pelo jogador
     * @param description descrição legível do que aconteceu
     */
    public EventOutcome(HazardEvent event, int turn, boolean applied, boolean suffered, String description) {
        this.event = event;
        this.turn = turn;
        this.applied = applied;
        this.suffered = suffered;
        this.description = description;
    }

    /**
     * @return o evento
     */
    public HazardEvent getEvent() {
        return event;
    }

    /**
     * @return o turno em que foi processado
     */
    public int getTurn() {
        return turn;
    }

    /**
     * @return true se foi aplicado
     */
    public boolean isApplied() {
        return applied;
    }

    /**
     * @return true se foi sofrido
     */
    public boolean isSuffered() {
        return suffered;
    }

    /**
     * @return descrição legível
     */
    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return description;
    }
}
