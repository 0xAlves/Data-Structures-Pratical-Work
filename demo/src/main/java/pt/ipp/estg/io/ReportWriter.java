package pt.ipp.estg.io;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import pt.ipp.estg.game.Decision;
import pt.ipp.estg.game.EventOutcome;
import pt.ipp.estg.game.Game;
import pt.ipp.estg.game.UsedResource;
import pt.ipp.estg.json.JsonArray;
import pt.ipp.estg.json.JsonObject;
import pt.ipp.estg.model.Location;
import pt.ipp.estg.model.Resource;
import pt.ipp.estg.model.Survivor;

/**
 * Exporta o relatório final de uma partida em JSON: percurso completo
 * (sequência cronológica de decisões), sobreviventes resgatados, eventos de
 * perigo sofridos, recursos utilizados e pontuação final.
 */
public final class ReportWriter {

    private ReportWriter() {
    }

    /**
     * Constrói o relatório da partida.
     *
     * @param game a partida (normalmente já terminada)
     * @param mode "MANUAL" ou "SIMULACAO"
     * @return o objeto JSON
     */
    public static JsonObject toJson(Game game, String mode) {
        JsonObject root = new JsonObject();
        root.put("mapa", game.getMap().getName());
        root.put("modo", mode);
        root.put("data", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        root.put("resultado", game.getStatus().getJsonName());
        root.put("motivo", game.getEndReason());
        root.put("turnosJogados", game.getCompletedTurns());
        root.put("tempoInicial", game.getMap().getInitialTime());
        root.put("tempoRestante", game.getTimeRemaining());
        root.put("localFinal", game.getCurrentLocation().getId());

        // percurso: locais por onde passou, pela ordem
        JsonArray route = new JsonArray();
        route.add(game.getMap().getStart().getId());
        for (Decision d : game.getDecisions()) {
            if (d.getDestination() != null) {
                route.add(d.getDestination().getId());
            }
        }
        root.put("percursoLocais", route);

        // decisões por ordem cronológica
        JsonArray decisions = new JsonArray();
        for (Decision d : game.getDecisions()) {
            JsonObject o = new JsonObject()
                    .put("turno", d.getTurn())
                    .put("acao", StateWriter.decisionJson(d))
                    .put("localNoFim", d.getLocationAfter().getId())
                    .put("tempoRestanteNoFim", d.getTimeAfter());
            JsonArray events = new JsonArray();
            for (EventOutcome e : d.getEvents()) {
                events.add(StateWriter.eventJson(e).put("descricao", e.getDescription()));
            }
            o.put("eventos", events);
            JsonArray lostNow = new JsonArray();
            for (Survivor s : d.getLostSurvivors()) {
                lostNow.add(s.getId());
            }
            o.put("sobreviventesPerdidos", lostNow);
            decisions.add(o);
        }
        root.put("decisoes", decisions);

        JsonArray rescued = new JsonArray();
        for (Survivor s : game.getRescued()) {
            rescued.add(new JsonObject()
                    .put("id", s.getId())
                    .put("nome", s.getName())
                    .put("local", s.getLocation().getId())
                    .put("valor", s.getValue())
                    .put("turno", s.getRescueTurn()));
        }
        root.put("sobreviventesResgatados", rescued);

        JsonArray lost = new JsonArray();
        for (Survivor s : game.getLost()) {
            lost.add(new JsonObject()
                    .put("id", s.getId())
                    .put("nome", s.getName())
                    .put("local", s.getLocation().getId())
                    .put("valor", s.getValue()));
        }
        root.put("sobreviventesPerdidos", lost);

        JsonArray suffered = new JsonArray();
        for (EventOutcome e : game.getSufferedEvents()) {
            suffered.add(StateWriter.eventJson(e).put("turno", e.getTurn()).put("descricao", e.getDescription()));
        }
        root.put("eventosSofridos", suffered);

        JsonArray processed = new JsonArray();
        for (EventOutcome e : game.getProcessedEvents()) {
            processed.add(StateWriter.eventJson(e).put("turno", e.getTurn()).put("descricao", e.getDescription()));
        }
        root.put("eventosProcessados", processed);

        JsonArray used = new JsonArray();
        for (UsedResource u : game.getUsedResources()) {
            used.add(StateWriter.resourceJson(u.getResource()).put("turno", u.getTurn()).put("efeito", u.getEffect()));
        }
        root.put("recursosUtilizados", used);

        JsonArray unused = new JsonArray();
        for (Resource r : game.getInventory()) {
            unused.add(StateWriter.resourceJson(r));
        }
        root.put("recursosNaoUtilizados", unused);

        JsonArray visited = new JsonArray();
        for (Location l : game.getVisitOrder()) {
            visited.add(l.getId());
        }
        root.put("locaisVisitados", visited);

        root.put("pontuacao", new JsonObject()
                .put("sobreviventes", game.getRescuedScore())
                .put("recursosNaoUtilizados", game.getUnusedResourcesScore())
                .put("penalizacoes", game.getPenaltyScore())
                .put("final", game.getFinalScore()));
        return root;
    }

    /**
     * Guarda o relatório num ficheiro com nome único dentro da pasta.
     *
     * @param game a partida
     * @param mode "MANUAL" ou "SIMULACAO"
     * @param folder pasta dos relatórios
     * @return o ficheiro criado
     * @throws IOException se não for possível escrever
     */
    public static Path save(Game game, String mode, Path folder) throws IOException {
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        String mapName = sanitize(game.getMap().getName());
        Path file = folder.resolve("relatorio-" + mapName + "-" + mode.toLowerCase() + "-" + stamp + ".json");
        FileUtils.writeAtomic(file, toJson(game, mode).toJson() + System.lineSeparator());
        return file;
    }

    private static String sanitize(String name) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            sb.append(Character.isLetterOrDigit(c) && c < 128 ? Character.toLowerCase(c) : '-');
        }
        String s = sb.toString().replaceAll("-+", "-");
        return s.isEmpty() ? "mapa" : s;
    }
}
