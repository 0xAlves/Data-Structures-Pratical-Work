package pt.ipp.estg.ui;

import datastructures.implementations.lists.ArrayUnorderedList;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Path;
import pt.ipp.estg.game.ActionResult;
import pt.ipp.estg.game.Game;
import pt.ipp.estg.game.RouteInfo;
import pt.ipp.estg.io.ReportWriter;
import pt.ipp.estg.io.StateWriter;
import pt.ipp.estg.model.GameMap;
import pt.ipp.estg.model.Location;
import pt.ipp.estg.model.Resource;
import pt.ipp.estg.model.Survivor;
import pt.ipp.estg.model.Trail;

/**
 * Modo manual: o jogador escolhe as ações através de um menu na consola.
 */
public class ManualMode {

    private final ConsoleInput in;
    private final PrintStream out;
    private final AppSettings settings;
    private final GamePrinter printer;

    /**
     * Cria o modo manual.
     *
     * @param in leitor
     * @param out destino
     * @param settings configuração
     */
    public ManualMode(ConsoleInput in, PrintStream out, AppSettings settings) {
        this.in = in;
        this.out = out;
        this.settings = settings;
        this.printer = new GamePrinter(out);
    }

    /**
     * Joga uma partida completa no mapa indicado.
     *
     * @param map o mapa (acabado de carregar)
     */
    public void play(GameMap map) {
        StateWriter states = new StateWriter(settings.getStatesFolder());
        Game game = new Game(map, states);
        Location routeTarget = null;
        out.println("Estados da partida a ser escritos em '" + settings.getStatesFolder()
                + "' (pode acompanhar no visualizador).");

        while (!game.isOver()) {
            printer.printStatus(game, routeTarget);
            Resource top = game.peekInventory();
            out.println("--- Ações (gastam o turno) ---");
            out.println("  1. Mover para um local adjacente");
            out.println("  2. Resgatar sobrevivente (custo " + game.getRules().getRescueCost() + ")");
            out.println("  3. Apanhar recurso (sem custo)");
            out.println("  4. Usar recurso" + (top == null ? " (não tem)" : " (" + top.getDescription() + ")"));
            out.println("  5. Consultar locais conhecidos (sem custo; deixa passar o turno)");
            out.println("--- Consultas (não gastam o turno) ---");
            out.println("  6. Caminho de menor custo até um local à escolha");
            out.println("  7. Histórico de decisões");
            out.println("  0. Desistir");
            int option = in.readInt("> ", 0, 7);

            switch (option) {
                case 1:
                    doMove(game);
                    break;
                case 2:
                    doRescue(game);
                    break;
                case 3:
                    doPickUp(game);
                    break;
                case 4:
                    report(game, game.useResource());
                    break;
                case 5: {
                    ActionResult r = game.consult();
                    if (r.isSuccess()) {
                        out.println(r.getMessage());
                        printer.printTurnSummary(game);
                    } else {
                        out.println("! " + r.getMessage());
                    }
                    break;
                }
                case 6:
                    routeTarget = doRouteQuery(game, routeTarget);
                    break;
                case 7:
                    printer.printHistory(game);
                    break;
                case 0:
                    if (in.readYesNo("Tem a certeza que quer desistir?")) {
                        game.giveUp();
                    }
                    break;
                default:
                    break;
            }
        }

        printer.printFinal(game);
        saveReport(game, "MANUAL");
        if (states.getLastError() != null) {
            out.println("Aviso: " + states.getLastError());
        }
    }

    private void doMove(Game game) {
        Location here = game.getCurrentLocation();
        ArrayUnorderedList<Trail> exits = game.getMap().getActiveTrailsFrom(here);
        Trail chosen = Menus.choose(in, out, "Mover para:", exits,
                t -> t.getOther(here).getName() + " (custo " + game.getEffectiveMoveCost(t) + ")");
        if (chosen == null) {
            return;
        }
        ActionResult r = game.move(chosen.getOther(here));
        out.println((r.isSuccess() ? "" : "! ") + r.getMessage());
        if (!r.isSuccess()) {
            return;
        }
        out.println("  1. Confirmar movimento");
        out.println("  2. Desfazer (voltar a " + here.getName() + " sem custo)");
        int option = in.readInt("> ", 1, 2);
        if (option == 2) {
            out.println(game.undoMove().getMessage());
        } else {
            game.confirmMove();
            printer.printTurnSummary(game);
        }
    }

    private void doRescue(Game game) {
        ArrayUnorderedList<Survivor> available = new ArrayUnorderedList<>();
        for (Survivor s : game.getCurrentLocation().getSurvivors()) {
            if (s.isAvailable()) {
                available.addToRear(s);
            }
        }
        if (available.isEmpty()) {
            out.println("! Não há sobreviventes disponíveis aqui.");
            return;
        }
        Survivor s = available.size() == 1 ? available.iterator().next()
                : Menus.choose(in, out, "Resgatar quem?", available,
                        x -> x.getName() + " (valor " + x.getValue() + ", " + x.getTurnsRemaining() + " turnos)");
        if (s != null) {
            report(game, game.rescue(s));
        }
    }

    private void doPickUp(Game game) {
        ArrayUnorderedList<Resource> resources = game.getCurrentLocation().getResources();
        if (resources.isEmpty()) {
            out.println("! Não há recursos aqui.");
            return;
        }
        Resource r = resources.size() == 1 ? resources.iterator().next()
                : Menus.choose(in, out, "Apanhar qual?", resources, Resource::getDescription);
        if (r != null) {
            report(game, game.pickUp(r));
        }
    }

    private Location doRouteQuery(Game game, Location current) {
        Location target = Menus.choose(in, out, "Caminho de menor custo (entre locais conhecidos) até:",
                game.getKnownLocations(), Location::getName);
        if (target == null) {
            return current;
        }
        RouteInfo route = game.findRoute(target, true);
        out.println(route == null ? "Não conhece nenhum caminho ativo até " + target.getName() + "."
                : "Caminho: " + route);
        out.println("(Este destino passa a ser mostrado no estado e é recalculado sempre que o mapa muda.)");
        return target;
    }

    private void report(Game game, ActionResult result) {
        if (result.isSuccess()) {
            out.println(result.getMessage());
            printer.printTurnSummary(game);
        } else {
            out.println("! " + result.getMessage());
        }
    }

    private void saveReport(Game game, String mode) {
        try {
            Path file = ReportWriter.save(game, mode, settings.getReportsFolder());
            out.println("Relatório final guardado em: " + file);
        } catch (IOException ex) {
            out.println("ERRO ao guardar o relatório: " + ex.getMessage());
        }
    }
}
