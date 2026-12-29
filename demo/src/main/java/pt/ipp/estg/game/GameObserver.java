package pt.ipp.estg.game;

/**
 * Observador de uma partida: é notificado no início e no fim de cada turno
 * (usado, por exemplo, para escrever os ficheiros de estado do visualizador).
 */
public interface GameObserver {

    /**
     * Chamado uma vez, com o estado inicial (turno 0).
     *
     * @param game a partida
     */
    void onGameStart(Game game);

    /**
     * Chamado no fim de cada turno completo (depois dos eventos e da verificação
     * de fim de jogo).
     *
     * @param game a partida
     */
    void onTurnEnd(Game game);
}
