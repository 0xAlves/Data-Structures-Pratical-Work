package pt.ipp.estg.io;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import pt.ipp.estg.game.Decision;
import pt.ipp.estg.game.EventOutcome;
import pt.ipp.estg.game.Game;
import pt.ipp.estg.game.GameObserver;
import pt.ipp.estg.game.RouteInfo;
import pt.ipp.estg.game.VisitedEntry;
import pt.ipp.estg.json.JsonArray;
import pt.ipp.estg.json.JsonNull;
import pt.ipp.estg.json.JsonObject;
import pt.ipp.estg.model.GameMap;
import pt.ipp.estg.model.HazardEvent;
import pt.ipp.estg.model.Location;
import pt.ipp.estg.model.Resource;
import pt.ipp.estg.model.Survivor;
import pt.ipp.estg.model.Trail;

/**
 * Escreve, no fim de cada turno, um ficheiro {@code estado-NNNN.json} com o
 * estado completo da partida, no formato 1.0 do visualizador disponibilizado
 * pelos docentes ({@code schema/estado-jogo.schema.json}).
 *
 * <p>
 * Ao iniciar uma partida, a pasta é limpa dos estados anteriores, para que o
 * visualizador detete que começou uma partida nova.</p>
 */
public class StateWriter implements GameObserver {

    private final Path folder;
    private String lastError;

    /**
     * Cria o escritor.
     *
     * @param folder pasta onde escrever os estados
     */
    public StateWriter(Path folder) {
        this.folder = folder;
    }

    /**
     * @return a pasta dos estados
     */
    public Path getFolder() {
        return folder;
    }

    /**
     * @return a última mensagem de erro de escrita, ou null
     */
    public String getLastError() {
        return lastError;
    }

    @Override
    public void onGameStart(Game game) {
        clearFolder();
        write(game);
    }

    @Override
    public void onTurnEnd(Game game) {
        write(game);
    }

    private void clearFolder() {
        File dir = folder.toFile();
        File[] files = dir.listFiles();
        if (files == null) {
            return;
        }
        for (File f : files) {
            String n = f.getName();
            if (n.startsWith("estado-") && (n.endsWith(".json") || n.endsWith(".tmp"))) {
                if (!f.delete()) {
                    lastError = "Não foi possível apagar " + f;
                }
            }
        }
    }

    private void write(Game game) {
        String name = String.format("estado-%04d.json", game.getCompletedTurns());
        try {
            FileUtils.writeAtomic(folder.resolve(name), toJson(game).toJson() + System.lineSeparator());
        } catch (IOException ex) {
            lastError = "Não foi possível escrever " + name + ": " + ex.getMessage();
        }
    }

    /**
     * Constrói o JSON do estado atual da partida.
     *
     * @param game a partida
     * @return o objeto JSON
     */
    public static JsonObject toJson(Game game) {
        GameMap map = game.getMap();
        JsonObject root = new JsonObject();
        root.put("versao", "1.0");
        root.put("turno", game.getCompletedTurns());
        root.put("tempoInicial", map.getInitialTime());
        root.put("partida", map.getStart().getId());
        root.put("extracao", map.getExtraction().getId());

        JsonArray inventory = new JsonArray();
        for (Resource r : game.getInventory()) {
            inventory.add(resourceJson(r));
        }
        root.put("jogador", new JsonObject()
                .put("local", game.getCurrentLocation().getId())
                .put("tempoRestante", game.getTimeRemaining())
                .put("pontuacao", game.getRescuedScore())
                .put("recursos", inventory));

        JsonArray locations = new JsonArray();
        for (Location l : map.getLocations()) {
            JsonObject lo = new JsonObject().put("id", l.getId()).put("nome", l.getName());
            if (!l.getDescription().isEmpty()) {
                lo.put("descricao", l.getDescription());
            }
            if (l.hasCoordinates()) {
                lo.put("x", l.getX()).put("y", l.getY());
            }
            lo.put("estado", l.getKnowledgeState());
            JsonArray res = new JsonArray();
            for (Resource r : l.getResources()) {
                res.add(resourceJson(r));
            }
            lo.put("recursos", res);
            locations.add(lo);
        }
        root.put("locais", locations);

        JsonArray trails = new JsonArray();
        for (Trail t : map.getTrails()) {
            trails.add(new JsonObject()
                    .put("origem", t.getOrigin().getId())
                    .put("destino", t.getDestination().getId())
                    .put("custo", t.getCost())
                    .put("estado", t.getStatus().getJsonName())
                    .put("criadoPorEvento", t.isCreatedByEvent()));
        }
        root.put("caminhos", trails);

        JsonArray survivors = new JsonArray();
        for (Survivor s : game.getAllSurvivors()) {
            survivors.add(new JsonObject()
                    .put("id", s.getId())
                    .put("nome", s.getName())
                    .put("local", s.getLocation().getId())
                    .put("valor", s.getValue())
                    .put("turnosRestantes", s.getTurnsRemaining())
                    .put("estado", s.getStatus().getJsonName()));
        }
        root.put("sobreviventes", survivors);

        root.put("ultimaAcao", decisionJson(game.getLastDecision()));

        JsonArray events = new JsonArray();
        if (game.getLastDecision() != null) {
            for (EventOutcome e : game.getLastTurnEvents()) {
                events.add(eventJson(e));
            }
        }
        root.put("eventos", events);

        JsonObject queries = new JsonObject();
        Survivor urgent = game.getMostUrgentSurvivor();
        queries.put("sobreviventeMaisUrgente", urgent == null ? null : urgent.getId());
        VisitedEntry closest = game.getClosestVisitedToExtraction();
        queries.put("visitadoMaisProximoExtracao", closest == null ? JsonNull.INSTANCE
                : new JsonObject().put("local", closest.getLocation().getId()).put("custo", closest.getCost()));
        RouteInfo route = game.findRoute(map.getExtraction(), true);
        if (route == null) {
            queries.put("caminhoMaisCurto", JsonNull.INSTANCE);
        } else {
            JsonArray path = new JsonArray();
            for (Location l : route.getPath()) {
                path.add(l.getId());
            }
            queries.put("caminhoMaisCurto", new JsonObject()
                    .put("destino", map.getExtraction().getId())
                    .put("percurso", path)
                    .put("custo", route.getCost()));
        }
        root.put("consultas", queries);

        if (game.isOver()) {
            root.put("fimDeJogo", new JsonObject()
                    .put("resultado", game.getStatus().getJsonName())
                    .put("motivo", game.getEndReason())
                    .put("pontuacaoFinal", game.getFinalScore()));
        } else {
            root.put("fimDeJogo", JsonNull.INSTANCE);
        }
        return root;
    }

    /**
     * JSON de um recurso.
     *
     * @param r o recurso
     * @return o objeto JSON
     */
    static JsonObject resourceJson(Resource r) {
        return new JsonObject()
                .put("id", r.getId())
                .put("tipo", r.getType().name())
                .put("descricao", r.getDescription());
    }

    /**
     * JSON de uma decisão (formato "ultimaAcao" do visualizador).
     *
     * @param d a decisão (pode ser null)
     * @return o objeto JSON ou JSON null
     */
    static pt.ipp.estg.json.JsonValue decisionJson(Decision d) {
        if (d == null) {
            return JsonNull.INSTANCE;
        }
        JsonObject o = new JsonObject()
                .put("tipo", d.getType().getJsonName())
                .put("descricao", d.getDescription());
        if (d.getOrigin() != null) {
            o.put("origem", d.getOrigin().getId());
        }
        if (d.getDestination() != null) {
            o.put("destino", d.getDestination().getId());
        }
        o.put("custo", d.getCost());
        if (d.getSurvivor() != null) {
            o.put("sobrevivente", d.getSurvivor().getId());
        }
        if (d.getResource() != null) {
            o.put("recurso", d.getResource().getId());
        }
        return o;
    }

    /**
     * JSON do resultado de um evento.
     *
     * @param e o resultado
     * @return o objeto JSON
     */
    static JsonObject eventJson(EventOutcome e) {
        HazardEvent ev = e.getEvent();
        JsonObject o = new JsonObject()
                .put("tipo", ev.getType().getJsonName())
                .put("origem", ev.getOriginId())
                .put("destino", ev.getDestinationId());
        if (ev.getType() == HazardEvent.Type.INCREASE_COST) {
            o.put("percentagem", ev.getPercentage());
        } else if (ev.getType() == HazardEvent.Type.CREATE_TRAIL) {
            o.put("custo", ev.getCost());
        }
        o.put("resultado", e.isApplied() ? "APLICADO" : "IGNORADO");
        o.put("sofrido", e.isSuffered());
        return o;
    }
}
