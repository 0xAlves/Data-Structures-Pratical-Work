package pt.ipp.estg.ui;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Path;
import pt.ipp.estg.game.Game;
import pt.ipp.estg.game.SimpleAgent;
import pt.ipp.estg.io.ReportWriter;
import pt.ipp.estg.io.StateWriter;
import pt.ipp.estg.model.GameMap;

/**
 * Modo simulação: o {@link SimpleAgent} joga sozinho até ao fim da partida e é
 * gerado o relatório final, sem intervenção humana.
 */
public class SimulationMode {

    /**
     * Limite de segurança de turnos (nunca deve ser atingido: o tempo diminui a
     * cada movimento e os turnos sem custo são limitados pelos eventos).
     */
    private static final int MAX_TURNS = 10_000;

    private final PrintStream out;
    private final AppSettings settings;
    private final GamePrinter printer;

    /**
     * Cria o modo simulação.
     *
     * @param out destino
     * @param settings configuração
     */
    public SimulationMode(PrintStream out, AppSettings settings) {
        this.out = out;
        this.settings = settings;
        this.printer = new GamePrinter(out);
    }

    /**
     * Simula uma partida completa.
     *
     * @param map o mapa (acabado de carregar)
     * @return a partida terminada
     */
    public Game run(GameMap map) {
        StateWriter states = new StateWriter(settings.getStatesFolder());
        Game game = new Game(map, states);
        SimpleAgent agent = new SimpleAgent();
        out.println("Simulação no mapa '" + map.getName() + "'. Estados em '" + settings.getStatesFolder() + "'.");

        int guard = 0;
        while (!game.isOver() && guard++ < MAX_TURNS) {
            printer.printStatus(game, null);
            String action = agent.playTurn(game);
            out.println("AGENTE: " + action);
            printer.printTurnSummary(game);
            pause();
        }
        if (!game.isOver()) {
            game.giveUp();
        }

        printer.printFinal(game);
        try {
            Path file = ReportWriter.save(game, "SIMULACAO", settings.getReportsFolder());
            out.println("Relatório final guardado em: " + file);
        } catch (IOException ex) {
            out.println("ERRO ao guardar o relatório: " + ex.getMessage());
        }
        if (states.getLastError() != null) {
            out.println("Aviso: " + states.getLastError());
        }
        return game;
    }

    private void pause() {
        if (settings.getSimulationDelayMs() > 0) {
            try {
                Thread.sleep(settings.getSimulationDelayMs());
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
