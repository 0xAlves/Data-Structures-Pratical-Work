package pt.ipp.estg;

import java.io.PrintStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import pt.ipp.estg.game.Game;
import pt.ipp.estg.model.GameMap;
import pt.ipp.estg.ui.AppSettings;
import pt.ipp.estg.ui.ConsoleInput;
import pt.ipp.estg.ui.InputClosedException;
import pt.ipp.estg.ui.ManualMode;
import pt.ipp.estg.ui.MapEditor;
import pt.ipp.estg.ui.Menus;
import pt.ipp.estg.ui.SimulationMode;

/**
 * Ponto de entrada da aplicação "Fuga do Vulcão".
 *
 * <p>
 * Sem argumentos abre o menu principal (modo manual, simulação, editor de
 * mapas, validação). O modo escolhe-se em tempo de execução, sem recompilar.
 * Opções da linha de comandos:</p>
 * <pre>
 *   --simular &lt;mapa.json&gt;    corre uma simulação e termina (sem interação)
 *   --validar &lt;mapa.json&gt;    valida um mapa e termina
 *   --mapas &lt;pasta&gt;          pasta dos mapas (por omissão: mapas)
 *   --estados &lt;pasta&gt;        pasta dos estados para o visualizador
 *                            (../fuga-do-vulcao-visualizador/estados, ou estados)
 *   --relatorios &lt;pasta&gt;     pasta dos relatórios finais (relatorios)
 *   --atraso &lt;ms&gt;            pausa entre turnos na simulação (0)
 * </pre>
 */
public final class Main {

    private Main() {
    }

    /**
     * Arranca a aplicação.
     *
     * @param args argumentos (ver descrição da classe)
     */
    public static void main(String[] args) {
        PrintStream out = System.out;
        AppSettings settings = new AppSettings();
        String simulate = null;
        String validate = null;

        for (int i = 0; i < args.length; i++) {
            String a = args[i];
            boolean hasValue = i + 1 < args.length;
            if (a.equals("--simular") && hasValue) {
                simulate = args[++i];
            } else if (a.equals("--validar") && hasValue) {
                validate = args[++i];
            } else if (a.equals("--mapas") && hasValue) {
                settings.setMapsFolder(Paths.get(args[++i]));
            } else if (a.equals("--estados") && hasValue) {
                settings.setStatesFolder(Paths.get(args[++i]));
            } else if (a.equals("--relatorios") && hasValue) {
                settings.setReportsFolder(Paths.get(args[++i]));
            } else if (a.equals("--atraso") && hasValue) {
                try {
                    settings.setSimulationDelayMs(Integer.parseInt(args[++i]));
                } catch (NumberFormatException ex) {
                    out.println("Valor inválido para --atraso: " + args[i]);
                }
            } else {
                out.println("Argumento desconhecido ou incompleto: " + a);
                printUsage(out);
                System.exit(2);
            }
        }

        if (validate != null) {
            System.exit(Menus.loadMap(Paths.get(validate), out) != null ? 0 : 1);
        }
        if (simulate != null) {
            GameMap map = Menus.loadMap(Paths.get(simulate), out);
            if (map == null) {
                System.exit(1);
            }
            Game game = new SimulationMode(out, settings).run(map);
            System.exit(game.getStatus() == pt.ipp.estg.game.GameStatus.VICTORY ? 0 : 3);
        }

        ConsoleInput in = new ConsoleInput(System.in, out);
        try {
            mainMenu(in, out, settings);
        } catch (InputClosedException ex) {
            out.println();
            out.println("Entrada terminada. Até à próxima!");
        }
    }

    private static void mainMenu(ConsoleInput in, PrintStream out, AppSettings settings) {
        out.println("==================================================");
        out.println("              FUGA DO VULCÃO");
        out.println("     Estruturas de Dados - ESTG 2026/2027");
        out.println("==================================================");
        while (true) {
            out.println();
            out.println("MENU PRINCIPAL");
            out.println("  1. Jogar (modo manual)");
            out.println("  2. Simulação (agente automático)");
            out.println("  3. Editor de mapas (criar / editar e guardar em JSON)");
            out.println("  4. Validar um mapa JSON");
            out.println("  0. Sair");
            int option = in.readInt("> ", 0, 4);
            if (option == 0) {
                out.println("Até à próxima!");
                return;
            }
            if (option == 3) {
                new MapEditor(in, out, settings).run();
                continue;
            }
            Path file = Menus.chooseMapFile(in, out, settings);
            if (file == null) {
                continue;
            }
            GameMap map = Menus.loadMap(file, out);
            if (map == null || option == 4) {
                if (map != null) {
                    out.println("O mapa é válido.");
                }
                continue;
            }
            if (option == 1) {
                new ManualMode(in, out, settings).play(map);
            } else {
                int delay = in.readIntOrDefault("Pausa entre turnos em ms (Enter = "
                        + settings.getSimulationDelayMs() + "): ", 0, 60_000, settings.getSimulationDelayMs());
                settings.setSimulationDelayMs(delay);
                new SimulationMode(out, settings).run(map);
            }
        }
    }

    private static void printUsage(PrintStream out) {
        out.println("Utilização: java -jar fuga-do-vulcao.jar [opções]");
        out.println("  --simular <mapa.json>   corre uma simulação e termina");
        out.println("  --validar <mapa.json>   valida um mapa e termina");
        out.println("  --mapas <pasta>         pasta dos mapas (mapas)");
        out.println("  --estados <pasta>       pasta dos estados para o visualizador");
        out.println("                          (../fuga-do-vulcao-visualizador/estados, ou estados)");
        out.println("  --relatorios <pasta>    pasta dos relatórios (relatorios)");
        out.println("  --atraso <ms>           pausa entre turnos na simulação (0)");
    }
}
