package pt.ipp.estg.json;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Testes do leitor/escritor de JSON.
 */
class JsonParserTest {

    @Test
    void parsesAllValueTypes() throws JsonParseException {
        JsonObject o = (JsonObject) JsonParser.parse(
                "{\"a\": 1, \"b\": -2.5e1, \"c\": \"t\\u00e9\\n\", \"d\": [true, false, null], \"e\": {}}");
        assertEquals(1.0, ((JsonNumber) o.get("a")).getValue());
        assertTrue(((JsonNumber) o.get("a")).isIntegral());
        assertEquals(-25.0, ((JsonNumber) o.get("b")).getValue());
        assertEquals("té\n", ((JsonString) o.get("c")).getValue());
        assertEquals(3, ((JsonArray) o.get("d")).size());
        assertEquals(0, ((JsonObject) o.get("e")).size());
    }

    @Test
    void writeThenParseGivesSameJson() throws JsonParseException {
        JsonObject o = new JsonObject().put("nome", "Água \"fresca\"").put("n", 3).put("ok", true)
                .put("lista", new JsonArray().add("x").add(2));
        String text = o.toJson();
        assertEquals(text, JsonParser.parse(text).toJson());
    }

    @Test
    void reportsLineAndColumnOfSyntaxErrors() {
        JsonParseException ex = assertThrows(JsonParseException.class,
                () -> JsonParser.parse("{\n  \"a\": 1,\n  \"b\" 2\n}"));
        assertEquals(3, ex.getLine());
    }

    @Test
    void rejectsDuplicateKeysAndTrailingContent() {
        assertThrows(JsonParseException.class, () -> JsonParser.parse("{\"a\":1,\"a\":2}"));
        assertThrows(JsonParseException.class, () -> JsonParser.parse("{} x"));
        assertThrows(JsonParseException.class, () -> JsonParser.parse("[1,]"));
        assertThrows(JsonParseException.class, () -> JsonParser.parse("\"sem fim"));
    }
}
