package pt.ipp.estg.ui;

import java.io.PrintStream;
import pt.ipp.estg.game.Decision;
import pt.ipp.estg.game.EventOutcome;
import pt.ipp.estg.game.Game;
import pt.ipp.estg.game.RouteInfo;
import pt.ipp.estg.game.VisitedEntry;
import pt.ipp.estg.model.Location;
import pt.ipp.estg.model.Resource;
import pt.ipp.estg.model.Survivor;
import pt.ipp.estg.model.Trail;

/**
 * Mostra o estado do jogo na consola. Usado nos dois modos, para que o estado
 * esteja sempre visível: posição, tempo, sobreviventes resgatados, recursos e
 * locais conhecidos.
 */
public class GamePrinter {

    private final PrintStream out;

    /**
     * Cria o impressor.
     *
     * @param out destino
     */
    public GamePrinter(PrintStream out) {
        this.out = out;
    }

    /**
     * Mostra o estado completo da partida.
     *
     * @param game a partida
     * @param routeTarget destino do caminho a mostrar (null = extração)
     */
    public void printStatus(Game game, Location routeTarget) {
        Location here = game.getCurrentLocation();
        out.println();
        out.println("==================== TURNO " + game.getCurrentTurn() + " ====================");
        out.println("Posição: " + here.getName() + "   |   Tempo restante: " + game.getTimeRemaining()
                + " / " + game.getMap().getInitialTime() + "   |   Pontos de resgates: " + game.getRescuedScore());
        out.println("Recursos (o 1.º é o próximo a usar): " + inventoryText(game)
                + (game.isRopeActive() ? "   [corda ativa no próximo movimento]" : ""));
        out.println("Sobreviventes resgatados: " + rescuedText(game));

        StringBuilder known = new StringBuilder();
        for (Location l : game.getKnownLocations()) {
            if (known.length() > 0) {
                known.append(", ");
            }
            known.append(l.getName()).append(l.isVisited() ? "*" : "");
        }
        out.println("Locais conhecidos (* = visitado): " + known);

        Survivor urgent = game.getMostUrgentSurvivor();
        out.println("Sobrevivente mais urgente: " + (urgent == null ? "nenhum disponível"
                : urgent.getName() + " em " + urgent.getLocation().getName() + " ("
                + urgent.getTurnsRemaining() + " turnos)"));
        VisitedEntry closest = game.getClosestVisitedToExtraction();
        out.println("Visitado mais próximo da extração: " + (closest == null ? "nenhum com caminho"
                : closest.getLocation().getName() + " (custo " + closest.getCost() + " quando foi visitado)"));

        Location target = routeTarget == null ? game.getMap().getExtraction() : routeTarget;
        RouteInfo route = game.findRoute(target, true);
        out.println("Caminho de menor custo conhecido até " + target.getName() + ": "
                + (route == null ? "ainda não conhecido" : route.toString()));

        out.println("--- Aqui (" + here.getName() + ") ---");
        StringBuilder survivorsHere = new StringBuilder();
        for (Survivor s : here.getSurvivors()) {
            if (s.isAvailable()) {
                survivorsHere.append(survivorsHere.length() > 0 ? ", " : "").append(s.getName())
                        .append(" (valor ").append(s.getValue()).append(", ").append(s.getTurnsRemaining())
                        .append(" turnos)");
            }
        }
        out.println("Sobreviventes: " + (survivorsHere.length() == 0 ? "nenhum" : survivorsHere));
        StringBuilder resourcesHere = new StringBuilder();
        for (Resource r : here.getResources()) {
            resourcesHere.append(resourcesHere.length() > 0 ? ", " : "").append(r.getDescription());
        }
        out.println("Recursos: " + (resourcesHere.length() == 0 ? "nenhum" : resourcesHere));
        StringBuilder exits = new StringBuilder();
        for (Trail t : game.getMap().getTrails()) {
            if (t.touches(here)) {
                exits.append(exits.length() > 0 ? ", " : "").append(t.getOther(here).getName());
                exits.append(t.isActive() ? " (custo " + game.getEffectiveMoveCost(t) + ")" : " [BLOQUEADO]");
            }
        }
        out.println("Caminhos daqui: " + (exits.length() == 0 ? "nenhum" : exits));
    }

    /**
     * Mostra o que aconteceu no fim do último turno (eventos e sobreviventes
     * perdidos).
     *
     * @param game a partida
     */
    public void printTurnSummary(Game game) {
        Decision d = game.getLastDecision();
        if (d == null) {
            return;
        }
        out.println(">> Turno " + d.getTurn() + ": " + d.getDescription() + " | tempo restante: " + d.getTimeAfter());
        for (Survivor s : d.getLostSurvivors()) {
            out.println("   ! " + s.getName() + " (" + s.getLocation().getName() + ") deixou de poder ser resgatado.");
        }
        boolean mapChanged = false;
        for (EventOutcome e : d.getEvents()) {
            out.println("   ! EVENTO: " + e.getDescription());
            mapChanged |= e.isApplied();
        }
        if (mapChanged && !game.isOver()) {
            RouteInfo route = game.findRoute(game.getMap().getExtraction(), true);
            out.println("   O mapa mudou. Caminho até à extração recalculado: "
                    + (route == null ? "sem caminho conhecido" : route.toString()));
        }
    }

    /**
     * Mostra o resultado final.
     *
     * @param game a partida terminada
     */
    public void printFinal(Game game) {
        out.println();
        out.println("##################################################");
        out.println("  FIM DA PARTIDA: " + (game.getStatus().getJsonName()));
        out.println("  " + game.getEndReason());
        out.println("  Turnos jogados: " + game.getCompletedTurns() + " | Tempo restante: " + game.getTimeRemaining());
        out.println("  Sobreviventes resgatados: " + rescuedText(game));
        out.println("  Pontuação: " + game.getRescuedScore() + " (resgates) + " + game.getUnusedResourcesScore()
                + " (recursos não usados) - " + game.getPenaltyScore() + " (" + game.getSufferedEvents().size()
                + " evento(s) sofrido(s)) = " + game.getFinalScore());
        out.println("##################################################");
    }

    /**
     * Mostra o histórico de decisões.
     *
     * @param game a partida
     */
    public void printHistory(Game game) {
        if (game.getDecisions().isEmpty()) {
            out.println("Ainda não foi tomada nenhuma decisão.");
            return;
        }
        out.println("Histórico de decisões (ordem cronológica):");
        for (Decision d : game.getDecisions()) {
            out.println("  " + d);
        }
    }

    private static String inventoryText(Game game) {
        StringBuilder sb = new StringBuilder();
        for (Resource r : game.getInventory()) {
            sb.append(sb.length() > 0 ? ", " : "").append(r.getDescription());
        }
        return sb.length() == 0 ? "nenhum" : sb.toString();
    }

    private static String rescuedText(Game game) {
        StringBuilder sb = new StringBuilder();
        for (Survivor s : game.getRescued()) {
            sb.append(sb.length() > 0 ? ", " : "").append(s.getName()).append(" (").append(s.getValue()).append(')');
        }
        return sb.length() == 0 ? "nenhum" : sb.toString();
    }
}
