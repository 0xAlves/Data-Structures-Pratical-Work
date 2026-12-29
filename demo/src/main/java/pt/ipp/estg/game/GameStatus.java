package pt.ipp.estg.game;

/**
 * Estado de uma partida.
 */
public enum GameStatus {
    /**
     * A partida está a decorrer.
     */
    IN_PROGRESS,
    /**
     * O jogador chegou ao ponto de extração.
     */
    VICTORY,
    /**
     * O tempo esgotou-se (ou o jogador ficou sem saída / desistiu).
     */
    DEFEAT;

    /**
     * @return "VITORIA", "DERROTA" ou "EM_CURSO"
     */
    public String getJsonName() {
        switch (this) {
            case VICTORY:
                return "VITORIA";
            case DEFEAT:
                return "DERROTA";
            default:
                return "EM_CURSO";
        }
    }
}
