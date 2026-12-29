package pt.ipp.estg.io;

import java.io.IOException;
import java.nio.file.Path;
import pt.ipp.estg.json.JsonArray;
import pt.ipp.estg.json.JsonObject;
import pt.ipp.estg.model.GameMap;
import pt.ipp.estg.model.GameRules;
import pt.ipp.estg.model.HazardEvent;
import pt.ipp.estg.model.Location;
import pt.ipp.estg.model.Resource;
import pt.ipp.estg.model.Survivor;
import pt.ipp.estg.model.Trail;

/**
 * Exporta mapas para JSON, no mesmo formato lido pelo {@link MapLoader}.
 */
public final class MapWriter {

    private MapWriter() {
    }

    /**
     * Converte o mapa para um objeto JSON.
     *
     * @param map o mapa
     * @return o objeto JSON
     */
    public static JsonObject toJson(GameMap map) {
        JsonObject root = new JsonObject();
        root.put("nome", map.getName());
        root.put("tempoInicial", map.getInitialTime());
        root.put("partida", map.getStart() == null ? null : map.getStart().getId());
        root.put("extracao", map.getExtraction() == null ? null : map.getExtraction().getId());

        GameRules r = map.getRules();
        root.put("regras", new JsonObject()
                .put(MapLoader.RULE_RESCUE, r.getRescueCost())
                .put(MapLoader.RULE_WATER, r.getWaterTimeBonus())
                .put(MapLoader.RULE_ROPE, r.getRopeDiscountPercent())
                .put(MapLoader.RULE_MEDKIT, r.getMedkitExtraTurns())
                .put(MapLoader.RULE_RESOURCE_VALUE, r.getUnusedResourceValue())
                .put(MapLoader.RULE_PENALTY, r.getEventPenalty()));

        JsonArray locations = new JsonArray();
        for (Location l : map.getLocations()) {
            JsonObject lo = new JsonObject()
                    .put("id", l.getId())
                    .put("nome", l.getName())
                    .put("descricao", l.getDescription());
            if (l.hasCoordinates()) {
                lo.put("x", l.getX()).put("y", l.getY());
            }
            JsonArray survivors = new JsonArray();
            for (Survivor s : l.getSurvivors()) {
                survivors.add(new JsonObject()
                        .put("id", s.getId())
                        .put("nome", s.getName())
                        .put("urgencia", s.getInitialUrgency())
                        .put("valor", s.getValue()));
            }
            lo.put("sobreviventes", survivors);
            JsonArray resources = new JsonArray();
            for (Resource res : l.getResources()) {
                resources.add(new JsonObject()
                        .put("id", res.getId())
                        .put("tipo", res.getType().name())
                        .put("descricao", res.getDescription()));
            }
            lo.put("recursos", resources);
            locations.add(lo);
        }
        root.put("locais", locations);

        JsonArray trails = new JsonArray();
        for (Trail t : map.getTrails()) {
            if (t.isActive() && !t.isCreatedByEvent()) {
                trails.add(new JsonObject()
                        .put("origem", t.getOrigin().getId())
                        .put("destino", t.getDestination().getId())
                        .put("custo", t.getCost()));
            }
        }
        root.put("caminhos", trails);

        JsonArray events = new JsonArray();
        for (HazardEvent e : map.getEvents()) {
            JsonObject eo = new JsonObject()
                    .put("turno", e.getTurn())
                    .put("tipo", e.getType().getJsonName())
                    .put("origem", e.getOriginId())
                    .put("destino", e.getDestinationId());
            if (e.getType() == HazardEvent.Type.INCREASE_COST) {
                eo.put("percentagem", e.getPercentage());
            } else if (e.getType() == HazardEvent.Type.CREATE_TRAIL) {
                eo.put("custo", e.getCost());
            }
            events.add(eo);
        }
        root.put("eventos", events);
        return root;
    }

    /**
     * Guarda o mapa num ficheiro JSON.
     *
     * @param map o mapa
     * @param file o ficheiro de destino
     * @throws IOException se não for possível escrever
     */
    public static void save(GameMap map, Path file) throws IOException {
        FileUtils.writeAtomic(file, toJson(map).toJson() + System.lineSeparator());
    }
}
