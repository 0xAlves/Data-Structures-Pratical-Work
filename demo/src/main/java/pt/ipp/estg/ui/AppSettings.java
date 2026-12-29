package pt.ipp.estg.ui;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Pastas usadas pela aplicação (configuráveis por argumentos da linha de
 * comandos).
 *
 * <p>Por omissão os estados são escritos na pasta {@code estados/} do
 * visualizador dos docentes ({@link #VISUALIZER_STATES_FOLDER}), se o jogo
 * for corrido a partir da pasta {@code demo} do repositório; caso contrário,
 * numa pasta {@code estados} local.</p>
 */
public class AppSettings {

    /** Pasta monitorizada pelo visualizador, relativa à pasta {@code demo}. */
    public static final Path VISUALIZER_STATES_FOLDER =
            Paths.get("..", "fuga-do-vulcao-visualizador", "estados");

    private Path mapsFolder = Paths.get("mapas");
    private Path statesFolder = defaultStatesFolder();
    private Path reportsFolder = Paths.get("relatorios");
    private int simulationDelayMs = 0;

    private static Path defaultStatesFolder() {
        if (Files.isDirectory(VISUALIZER_STATES_FOLDER)) {
            return VISUALIZER_STATES_FOLDER.normalize();
        }
        return Paths.get("estados");
    }

    /**
     * @return pasta dos mapas
     */
    public Path getMapsFolder() {
        return mapsFolder;
    }

    /**
     * @param mapsFolder pasta dos mapas
     */
    public void setMapsFolder(Path mapsFolder) {
        this.mapsFolder = mapsFolder;
    }

    /**
     * @return pasta onde se escrevem os estados para o visualizador
     */
    public Path getStatesFolder() {
        return statesFolder;
    }

    /**
     * @param statesFolder pasta dos estados
     */
    public void setStatesFolder(Path statesFolder) {
        this.statesFolder = statesFolder;
    }

    /**
     * @return pasta dos relatórios finais
     */
    public Path getReportsFolder() {
        return reportsFolder;
    }

    /**
     * @param reportsFolder pasta dos relatórios
     */
    public void setReportsFolder(Path reportsFolder) {
        this.reportsFolder = reportsFolder;
    }

    /**
     * @return pausa entre turnos na simulação (ms)
     */
    public int getSimulationDelayMs() {
        return simulationDelayMs;
    }

    /**
     * @param simulationDelayMs pausa entre turnos na simulação (ms)
     */
    public void setSimulationDelayMs(int simulationDelayMs) {
        this.simulationDelayMs = Math.max(0, simulationDelayMs);
    }
}
