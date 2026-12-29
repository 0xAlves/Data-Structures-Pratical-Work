package pt.ipp.estg.io;

import datastructures.implementations.lists.ArrayUnorderedList;
import java.io.IOException;
import java.nio.file.Path;
import pt.ipp.estg.json.JsonArray;
import pt.ipp.estg.json.JsonNumber;
import pt.ipp.estg.json.JsonObject;
import pt.ipp.estg.json.JsonParseException;
import pt.ipp.estg.json.JsonParser;
import pt.ipp.estg.json.JsonString;
import pt.ipp.estg.json.JsonValue;
import pt.ipp.estg.model.GameMap;
import pt.ipp.estg.model.GameRules;
import pt.ipp.estg.model.HazardEvent;
import pt.ipp.estg.model.Location;
import pt.ipp.estg.model.Resource;
import pt.ipp.estg.model.ResourceType;
import pt.ipp.estg.model.Survivor;

/**
 * Importa mapas em JSON, <b>validando</b> a estrutura, os tipos e as
 * referências entre locais, caminhos e eventos. Um mapa inválido é rejeitado
 * com uma {@link MapValidationException} que lista todos os problemas
 * encontrados.
 *
 * <h2>Formato</h2>
 * <pre>
 * {
 *   "nome": "Ilha do exemplo",              (opcional)
 *   "tempoInicial": 15,                      (inteiro &gt; 0)
 *   "partida": "praia",                      (id de um local)
 *   "extracao": "extracao",                  (id de outro local)
 *   "regras": { "custoResgate": 2, ... },    (opcional, ver GameRules)
 *   "locais": [
 *     { "id": "vila", "nome": "Vila", "descricao": "...", "x": 420, "y": 150,
 *       "sobreviventes": [ { "id": "s1", "nome": "...", "urgencia": 3, "valor": 10 } ],
 *       "recursos": [ { "id": "agua1", "tipo": "AGUA", "descricao": "Água" } ] }
 *   ],
 *   "caminhos": [ { "origem": "praia", "destino": "vila", "custo": 3 } ],
 *   "eventos": [
 *     { "turno": 4, "tipo": "BLOQUEAR", "origem": "floresta", "destino": "penhasco" },
 *     { "turno": 5, "tipo": "AUMENTAR_CUSTO", "origem": "a", "destino": "b", "percentagem": 50 },
 *     { "turno": 6, "tipo": "CRIAR_CAMINHO", "origem": "a", "destino": "c", "custo": 5 }
 *   ]
 * }
 * </pre>
 */
public final class MapLoader {

    /**
     * Chaves do bloco "regras".
     */
    static final String RULE_RESCUE = "custoResgate";
    static final String RULE_WATER = "aguaTempo";
    static final String RULE_ROPE = "cordaPercentagem";
    static final String RULE_MEDKIT = "kitMedicoTurnos";
    static final String RULE_RESOURCE_VALUE = "valorRecurso";
    static final String RULE_PENALTY = "penalizacaoEvento";

    private final ArrayUnorderedList<String> errors = new ArrayUnorderedList<>();

    private MapLoader() {
    }

    /**
     * Lê e valida um mapa a partir de um ficheiro.
     *
     * @param file o ficheiro JSON
     * @return o mapa
     * @throws MapValidationException se o ficheiro não existir, não for JSON
     * válido ou o mapa for inválido
     */
    public static GameMap loadFile(Path file) throws MapValidationException {
        String text;
        try {
            text = FileUtils.read(file);
        } catch (IOException ex) {
            throw new MapValidationException("Não foi possível ler o ficheiro '" + file + "': " + ex.getMessage());
        }
        return load(text);
    }

    /**
     * Lê e valida um mapa a partir de texto JSON.
     *
     * @param json o texto
     * @return o mapa
     * @throws MapValidationException se o JSON ou o mapa forem inválidos
     */
    public static GameMap load(String json) throws MapValidationException {
        JsonValue root;
        try {
            root = JsonParser.parse(json);
        } catch (JsonParseException ex) {
            throw new MapValidationException("JSON mal formado (" + ex.getMessage() + ")");
        }
        MapLoader loader = new MapLoader();
        GameMap map = loader.build(root);
        if (!loader.errors.isEmpty()) {
            throw new MapValidationException(loader.errors);
        }
        return map;
    }

    // ------------------------------------------------------------------
    // Construção do mapa
    // ------------------------------------------------------------------
    private GameMap build(JsonValue rootValue) {
        if (rootValue.getType() != JsonValue.Type.OBJECT) {
            error("O ficheiro tem de conter um objeto JSON ({ ... }), mas contém um(a) "
                    + rootValue.getType().getDescription() + ".");
            return null;
        }
        JsonObject root = (JsonObject) rootValue;

        String name = optString(root, "nome", "mapa", "Mapa sem nome");
        Integer time = reqInt(root, "tempoInicial", "mapa", 1);
        GameMap map = new GameMap(name, time == null ? 1 : time);

        if (root.has("regras")) {
            map.setRules(readRules(root.get("regras")));
        }

        // locais
        JsonArray locations = reqArray(root, "locais", "mapa");
        if (locations != null) {
            if (locations.size() < 2) {
                error("O mapa tem de ter pelo menos 2 locais (tem " + locations.size() + ").");
            }
            int i = 0;
            for (JsonValue v : locations) {
                readLocation(map, v, "locais[" + i++ + "]");
            }
        }

        // partida e extração
        String startId = reqString(root, "partida", "mapa");
        String extractionId = reqString(root, "extracao", "mapa");
        Location start = startId == null ? null : map.getLocation(startId);
        Location extraction = extractionId == null ? null : map.getLocation(extractionId);
        if (startId != null && start == null) {
            error("O ponto de partida refere o local inexistente '" + startId + "'.");
        }
        if (extractionId != null && extraction == null) {
            error("O ponto de extração refere o local inexistente '" + extractionId + "'.");
        }
        if (start != null && extraction != null && start.equals(extraction)) {
            error("O ponto de partida e o ponto de extração têm de ser locais diferentes.");
        }
        if (start != null) {
            map.setStart(start);
        }
        if (extraction != null) {
            map.setExtraction(extraction);
        }

        // caminhos
        JsonArray trails = reqArray(root, "caminhos", "mapa");
        if (trails != null) {
            int i = 0;
            for (JsonValue v : trails) {
                readTrail(map, v, "caminhos[" + i++ + "]");
            }
        }

        // eventos (opcional: um mapa pode não ter eventos)
        JsonArray events = optArray(root, "eventos", "mapa");
        if (events != null) {
            int i = 0;
            for (JsonValue v : events) {
                readEvent(map, v, "eventos[" + i++ + "]");
            }
        }
        return map;
    }

    private GameRules readRules(JsonValue value) {
        GameRules rules = new GameRules();
        JsonObject o = asObject(value, "regras");
        if (o == null) {
            return rules;
        }
        Integer v;
        if ((v = optInt(o, RULE_RESCUE, "regras", 0)) != null) {
            rules.setRescueCost(v);
        }
        if ((v = optInt(o, RULE_WATER, "regras", 0)) != null) {
            rules.setWaterTimeBonus(v);
        }
        if ((v = optInt(o, RULE_ROPE, "regras", 0)) != null) {
            if (v > 100) {
                error("regras: '" + RULE_ROPE + "' tem de estar entre 0 e 100 (valor: " + v + ").");
            } else {
                rules.setRopeDiscountPercent(v);
            }
        }
        if ((v = optInt(o, RULE_MEDKIT, "regras", 0)) != null) {
            rules.setMedkitExtraTurns(v);
        }
        if ((v = optInt(o, RULE_RESOURCE_VALUE, "regras", 0)) != null) {
            rules.setUnusedResourceValue(v);
        }
        if ((v = optInt(o, RULE_PENALTY, "regras", 0)) != null) {
            rules.setEventPenalty(v);
        }
        return rules;
    }

    private void readLocation(GameMap map, JsonValue value, String ctx) {
        JsonObject o = asObject(value, ctx);
        if (o == null) {
            return;
        }
        String id = reqId(o, "id", ctx);
        if (id == null) {
            return;
        }
        ctx = "local '" + id + "'";
        if (map.getLocation(id) != null) {
            error("Há dois locais com o mesmo id '" + id + "'.");
            return;
        }
        Location location = new Location(id, optString(o, "nome", ctx, id), optString(o, "descricao", ctx, ""));

        Double x = optNumber(o, "x", ctx);
        Double y = optNumber(o, "y", ctx);
        if (x != null && y != null) {
            if (x < 0 || x > 1000 || y < 0 || y > 600) {
                error(ctx + ": as coordenadas têm de estar entre 0..1000 (x) e 0..600 (y).");
            } else {
                location.setCoordinates(x, y);
            }
        } else if (x != null || y != null) {
            error(ctx + ": indique as duas coordenadas (x e y) ou nenhuma.");
        }
        map.addLocation(location);

        JsonArray survivors = optArray(o, "sobreviventes", ctx);
        if (survivors != null) {
            int i = 0;
            for (JsonValue v : survivors) {
                readSurvivor(map, location, v, ctx + ", sobreviventes[" + i++ + "]");
            }
        }
        JsonArray resources = optArray(o, "recursos", ctx);
        if (resources != null) {
            int i = 0;
            for (JsonValue v : resources) {
                readResource(map, location, v, ctx + ", recursos[" + i++ + "]");
            }
        }
    }

    private void readSurvivor(GameMap map, Location location, JsonValue value, String ctx) {
        JsonObject o = asObject(value, ctx);
        if (o == null) {
            return;
        }
        String id = reqId(o, "id", ctx);
        Integer urgency = reqInt(o, "urgencia", ctx, 1);
        Integer points = reqInt(o, "valor", ctx, 0);
        String name = optString(o, "nome", ctx, id);
        if (id == null || urgency == null || points == null) {
            return;
        }
        if (map.findSurvivor(id) != null) {
            error("Há dois sobreviventes com o mesmo id '" + id + "'.");
            return;
        }
        location.addSurvivor(new Survivor(id, name, location, urgency, points));
    }

    private void readResource(GameMap map, Location location, JsonValue value, String ctx) {
        JsonObject o = asObject(value, ctx);
        if (o == null) {
            return;
        }
        String id = reqId(o, "id", ctx);
        String typeName = reqString(o, "tipo", ctx);
        String description = optString(o, "descricao", ctx, "");
        if (id == null || typeName == null) {
            return;
        }
        ResourceType type = ResourceType.fromName(typeName);
        if (type == null) {
            error(ctx + ": tipo de recurso '" + typeName + "' desconhecido (válidos: "
                    + ResourceType.validNames() + ").");
            return;
        }
        if (map.findResource(id) != null) {
            error("Há dois recursos com o mesmo id '" + id + "'.");
            return;
        }
        location.addResource(new Resource(id, type, description));
    }

    private void readTrail(GameMap map, JsonValue value, String ctx) {
        JsonObject o = asObject(value, ctx);
        if (o == null) {
            return;
        }
        String originId = reqString(o, "origem", ctx);
        String destinationId = reqString(o, "destino", ctx);
        Integer cost = reqInt(o, "custo", ctx, 1);
        if (originId == null || destinationId == null || cost == null) {
            return;
        }
        Location a = map.getLocation(originId);
        Location b = map.getLocation(destinationId);
        if (a == null) {
            error(ctx + ": a origem refere o local inexistente '" + originId + "'.");
        }
        if (b == null) {
            error(ctx + ": o destino refere o local inexistente '" + destinationId + "'.");
        }
        if (a == null || b == null) {
            return;
        }
        if (a.equals(b)) {
            error(ctx + ": um caminho tem de ligar dois locais diferentes ('" + originId + "').");
            return;
        }
        if (map.findTrail(a, b) != null) {
            error(ctx + ": caminho repetido entre '" + originId + "' e '" + destinationId
                    + "' (os caminhos são bidirecionais).");
            return;
        }
        map.addTrail(a, b, cost, false);
    }

    private void readEvent(GameMap map, JsonValue value, String ctx) {
        JsonObject o = asObject(value, ctx);
        if (o == null) {
            return;
        }
        Integer turn = reqInt(o, "turno", ctx, 1);
        String typeName = reqString(o, "tipo", ctx);
        String originId = reqString(o, "origem", ctx);
        String destinationId = reqString(o, "destino", ctx);
        if (turn == null || typeName == null || originId == null || destinationId == null) {
            return;
        }
        HazardEvent.Type type = HazardEvent.Type.fromJsonName(typeName);
        if (type == null) {
            error(ctx + ": tipo de evento '" + typeName
                    + "' desconhecido (válidos: BLOQUEAR, AUMENTAR_CUSTO, CRIAR_CAMINHO).");
            return;
        }
        boolean ok = true;
        if (map.getLocation(originId) == null) {
            error(ctx + ": a origem refere o local inexistente '" + originId + "'.");
            ok = false;
        }
        if (map.getLocation(destinationId) == null) {
            error(ctx + ": o destino refere o local inexistente '" + destinationId + "'.");
            ok = false;
        }
        if (ok && originId.equals(destinationId)) {
            error(ctx + ": a origem e o destino têm de ser diferentes.");
            ok = false;
        }
        int percentage = 0;
        int cost = 0;
        if (type == HazardEvent.Type.INCREASE_COST) {
            Integer p = reqInt(o, "percentagem", ctx, 1);
            if (p == null) {
                ok = false;
            } else {
                percentage = p;
            }
        } else if (type == HazardEvent.Type.CREATE_TRAIL) {
            Integer c = reqInt(o, "custo", ctx, 1);
            if (c == null) {
                ok = false;
            } else {
                cost = c;
            }
        }
        if (ok) {
            map.addEvent(new HazardEvent(turn, type, originId, destinationId, percentage, cost));
        }
    }

    // ------------------------------------------------------------------
    // Validação de campos
    // ------------------------------------------------------------------
    private void error(String message) {
        errors.addToRear(message);
    }

    private JsonObject asObject(JsonValue value, String ctx) {
        if (value == null || value.getType() != JsonValue.Type.OBJECT) {
            error(ctx + ": esperava um objeto ({ ... })"
                    + (value == null ? "." : ", mas encontrou " + value.getType().getDescription() + "."));
            return null;
        }
        return (JsonObject) value;
    }

    private String reqString(JsonObject o, String key, String ctx) {
        JsonValue v = o.get(key);
        if (v == null || v.getType() == JsonValue.Type.NULL) {
            error(ctx + ": falta o campo obrigatório '" + key + "'.");
            return null;
        }
        if (v.getType() != JsonValue.Type.STRING) {
            error(ctx + ": o campo '" + key + "' tem de ser texto, mas é " + v.getType().getDescription() + ".");
            return null;
        }
        String s = ((JsonString) v).getValue().trim();
        if (s.isEmpty()) {
            error(ctx + ": o campo '" + key + "' não pode estar vazio.");
            return null;
        }
        return s;
    }

    private String reqId(JsonObject o, String key, String ctx) {
        String id = reqString(o, key, ctx);
        if (id != null && !isValidId(id)) {
            error(ctx + ": o id '" + id + "' só pode ter letras, dígitos, '_' ou '-'.");
            return null;
        }
        return id;
    }

    /**
     * Indica se o texto é um identificador válido (letras, dígitos, '_' ou
     * '-').
     *
     * @param id o texto
     * @return true se for válido
     */
    public static boolean isValidId(String id) {
        if (id == null || id.isEmpty()) {
            return false;
        }
        for (int i = 0; i < id.length(); i++) {
            char c = id.charAt(i);
            boolean ok = (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')
                    || c == '_' || c == '-';
            if (!ok) {
                return false;
            }
        }
        return true;
    }

    private String optString(JsonObject o, String key, String ctx, String defaultValue) {
        JsonValue v = o.get(key);
        if (v == null || v.getType() == JsonValue.Type.NULL) {
            return defaultValue;
        }
        if (v.getType() != JsonValue.Type.STRING) {
            error(ctx + ": o campo '" + key + "' tem de ser texto, mas é " + v.getType().getDescription() + ".");
            return defaultValue;
        }
        return ((JsonString) v).getValue();
    }

    private Integer reqInt(JsonObject o, String key, String ctx, int min) {
        if (!o.has(key)) {
            error(ctx + ": falta o campo obrigatório '" + key + "'.");
            return null;
        }
        return optInt(o, key, ctx, min);
    }

    private Integer optInt(JsonObject o, String key, String ctx, int min) {
        JsonValue v = o.get(key);
        if (v == null || v.getType() == JsonValue.Type.NULL) {
            return null;
        }
        if (v.getType() != JsonValue.Type.NUMBER) {
            error(ctx + ": o campo '" + key + "' tem de ser um número inteiro, mas é "
                    + v.getType().getDescription() + ".");
            return null;
        }
        JsonNumber n = (JsonNumber) v;
        if (!n.isIntegral() || Math.abs(n.getValue()) > Integer.MAX_VALUE) {
            error(ctx + ": o campo '" + key + "' tem de ser um número inteiro (valor: " + n.getValue() + ").");
            return null;
        }
        int value = (int) n.getValue();
        if (value < min) {
            error(ctx + ": o campo '" + key + "' tem de ser maior ou igual a " + min + " (valor: " + value + ").");
            return null;
        }
        return value;
    }

    private Double optNumber(JsonObject o, String key, String ctx) {
        JsonValue v = o.get(key);
        if (v == null || v.getType() == JsonValue.Type.NULL) {
            return null;
        }
        if (v.getType() != JsonValue.Type.NUMBER) {
            error(ctx + ": o campo '" + key + "' tem de ser um número, mas é " + v.getType().getDescription() + ".");
            return null;
        }
        return ((JsonNumber) v).getValue();
    }

    private JsonArray reqArray(JsonObject o, String key, String ctx) {
        if (!o.has(key)) {
            error(ctx + ": falta o campo obrigatório '" + key + "' (lista).");
            return null;
        }
        return optArray(o, key, ctx);
    }

    private JsonArray optArray(JsonObject o, String key, String ctx) {
        JsonValue v = o.get(key);
        if (v == null || v.getType() == JsonValue.Type.NULL) {
            return null;
        }
        if (v.getType() != JsonValue.Type.ARRAY) {
            error(ctx + ": o campo '" + key + "' tem de ser uma lista ([ ... ]), mas é "
                    + v.getType().getDescription() + ".");
            return null;
        }
        return (JsonArray) v;
    }
}
