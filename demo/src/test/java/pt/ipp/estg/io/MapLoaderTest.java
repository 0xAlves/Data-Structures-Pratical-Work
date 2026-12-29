package pt.ipp.estg.io;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Paths;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.model.GameMap;

/**
 * Testes da importação/exportação e validação de mapas.
 */
class MapLoaderTest {

    @Test
    void loadsExampleMap() throws MapValidationException {
        GameMap map = MapLoader.loadFile(Paths.get("mapas", "figura1.json"));
        assertEquals(6, map.getLocations().size());
        assertEquals(7, map.getTrails().size());
        assertEquals(1, map.getEvents().size());
        assertEquals("praia", map.getStart().getId());
        assertEquals("extracao", map.getExtraction().getId());
        assertEquals(15, map.getInitialTime());
        assertNotNull(map.findSurvivor("s1"));
        assertNotNull(map.findResource("agua1"));
    }

    @Test
    void exportThenImportKeepsTheMap() throws MapValidationException {
        GameMap original = MapLoader.loadFile(Paths.get("mapas", "ilha-grande.json"));
        String json = MapWriter.toJson(original).toJson();
        GameMap copy = MapLoader.load(json);
        assertEquals(json, MapWriter.toJson(copy).toJson());
    }

    @Test
    void invalidMapListsAllErrors() {
        MapValidationException ex = assertThrows(MapValidationException.class,
                () -> MapLoader.loadFile(Paths.get("mapas", "invalido-exemplo.json")));
        assertTrue(ex.getErrors().size() >= 8, ex.getMessage());
        assertTrue(ex.getMessage().contains("lua"));
        assertTrue(ex.getMessage().contains("LANTERNA"));
    }

    @Test
    void rejectsMalformedJsonAndWrongTypes() {
        assertThrows(MapValidationException.class, () -> MapLoader.load("{ \"locais\": [ }"));
        assertThrows(MapValidationException.class, () -> MapLoader.load("[1, 2]"));
        MapValidationException ex = assertThrows(MapValidationException.class, () -> MapLoader.load(
                "{\"tempoInicial\": \"dez\", \"partida\": \"a\", \"extracao\": \"a\","
                + " \"locais\": [{\"id\": \"a\"}, {\"id\": \"b c\"}], \"caminhos\": [{\"origem\": \"a\", \"destino\": \"a\", \"custo\": 1}]}"));
        assertTrue(ex.getMessage().contains("tempoInicial"));
        assertTrue(ex.getMessage().contains("diferentes"));
        assertTrue(ex.getMessage().contains("b c"));
    }

    @Test
    void rejectsMissingFile() {
        assertThrows(MapValidationException.class, () -> MapLoader.loadFile(Paths.get("mapas", "nao-existe.json")));
    }
}
