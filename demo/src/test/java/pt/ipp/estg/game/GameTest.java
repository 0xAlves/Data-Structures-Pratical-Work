package pt.ipp.estg.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Paths;
import org.junit.jupiter.api.Test;
import pt.ipp.estg.io.MapLoader;
import pt.ipp.estg.io.MapValidationException;
import pt.ipp.estg.model.GameMap;
import pt.ipp.estg.model.Location;
import pt.ipp.estg.model.Resource;
import pt.ipp.estg.model.ResourceType;
import pt.ipp.estg.model.Survivor;
import pt.ipp.estg.model.Trail;

/**
 * Testes das regras do jogo.
 */
class GameTest {

    private static GameMap load(String name) throws MapValidationException {
        return MapLoader.loadFile(Paths.get("mapas", name));
    }

    private static Location loc(Game g, String id) {
        return g.getMap().getLocation(id);
    }

    /**
     * Reproduz a tabela do "Exemplo Ilustrativo" do enunciado.
     */
    @Test
    void reproducesStatementExample() throws MapValidationException {
        Game g = new Game(load("figura1.json"));
        assertEquals(15, g.getTimeRemaining());

        assertTrue(g.move(loc(g, "vila")).isSuccess());
        g.confirmMove();
        assertEquals(12, g.getTimeRemaining());

        assertTrue(g.rescue(null).isSuccess());
        assertEquals(10, g.getTimeRemaining());
        assertEquals(10, g.getRescuedScore());

        g.move(loc(g, "caverna"));
        g.confirmMove();
        assertEquals(5, g.getTimeRemaining());

        assertTrue(g.consult().isSuccess());
        assertEquals(5, g.getTimeRemaining());
        Trail blocked = g.getMap().findTrail(loc(g, "floresta"), loc(g, "penhasco"));
        assertFalse(blocked.isActive(), "o evento do turno 4 bloqueia Floresta-Penhasco");
        assertEquals(1, g.getLastTurnEvents().size());

        g.move(loc(g, "extracao"));
        g.confirmMove();
        assertEquals(1, g.getTimeRemaining());
        assertEquals(GameStatus.VICTORY, g.getStatus());
        assertEquals(5, g.getCompletedTurns());
        assertEquals(10, g.getFinalScore());
        assertEquals(5, g.getDecisions().size());
    }

    @Test
    void movesMustBeToAdjacentActiveTrailsAndAffordable() throws MapValidationException {
        GameMap map = load("figura1.json");
        map.setInitialTime(3);
        Game g = new Game(map);
        assertFalse(g.move(loc(g, "caverna")).isSuccess(), "não adjacente");
        assertFalse(g.move(loc(g, "floresta")).isSuccess(), "custa 4, só tem 3");
        assertEquals(1, g.getCurrentTurn(), "tentativas falhadas não gastam o turno");
        assertEquals(3, g.getTimeRemaining());
        assertTrue(g.move(loc(g, "vila")).isSuccess(), "custa 3: pode ficar com 0");
    }

    @Test
    void undoRestoresPositionAndTimeWithoutSpendingTheTurn() throws MapValidationException {
        Game g = new Game(load("figura1.json"));
        g.move(loc(g, "vila"));
        assertTrue(g.hasPendingMove());
        assertFalse(g.rescue(null).isSuccess(), "com movimento pendente não se pode fazer outra ação");
        assertTrue(g.undoMove().isSuccess());
        assertEquals("praia", g.getCurrentLocation().getId());
        assertEquals(15, g.getTimeRemaining());
        assertEquals(1, g.getCurrentTurn());
        assertFalse(loc(g, "vila").isVisited());
        assertFalse(g.undoMove().isSuccess(), "não há nada para desfazer");
    }

    @Test
    void urgencyDecreasesEachTurnAndSurvivorIsLostAtZero() throws MapValidationException {
        Game g = new Game(load("figura1.json"));
        Survivor s1 = g.getMap().findSurvivor("s1");
        assertEquals(s1, g.getMostUrgentSurvivor());
        g.consult();
        g.consult();
        assertEquals(1, s1.getTurnsRemaining());
        g.consult();
        assertEquals(Survivor.Status.LOST, s1.getStatus());
        assertTrue(g.getLost().contains(s1));
        assertEquals("s2", g.getMostUrgentSurvivor().getId());
    }

    @Test
    void resourcesAreLastInFirstOut() throws MapValidationException {
        Game g = new Game(load("ilha-grande.json"));
        g.pickUp(null); // corda (porto)
        g.move(loc(g, "aldeia"));
        g.confirmMove();
        g.pickUp(null); // água (aldeia)
        assertEquals(ResourceType.AGUA, g.peekInventory().getType());
        int before = g.getTimeRemaining();
        assertTrue(g.useResource().isSuccess());
        assertEquals(before + 5, g.getTimeRemaining());
        assertEquals(ResourceType.CORDA, g.peekInventory().getType());
    }

    @Test
    void ropeHalvesNextMoveAndUndoGivesItBack() throws MapValidationException {
        Game g = new Game(load("ilha-grande.json"));
        g.pickUp(null); // corda
        assertTrue(g.useResource().isSuccess());
        assertTrue(g.isRopeActive());
        Trail toAldeia = g.getMap().findTrail(loc(g, "porto"), loc(g, "aldeia"));
        assertEquals(2, g.getEffectiveMoveCost(toAldeia));
        g.move(loc(g, "aldeia"));
        assertFalse(g.isRopeActive());
        g.undoMove();
        assertTrue(g.isRopeActive(), "desfazer repõe a corda");
        g.move(loc(g, "aldeia"));
        g.confirmMove();
        assertEquals(24, g.getTimeRemaining());
    }

    @Test
    void medkitNeedsSurvivorHereAndExtendsUrgency() throws MapValidationException {
        Game g = new Game(load("ilha-grande.json"));
        Resource kit = g.getMap().findResource("kit1");
        loc(g, "mercado").removeResource(kit);
        loc(g, "porto").addResource(kit);
        g.pickUp(kit);
        assertFalse(g.useResource().isSuccess(), "não há sobreviventes no Porto");
        g.move(loc(g, "farol"));
        g.confirmMove();
        Survivor faroleira = g.getMap().findSurvivor("s2");
        int before = faroleira.getTurnsRemaining();
        assertTrue(g.useResource().isSuccess());
        assertEquals(before + 3 - 1, faroleira.getTurnsRemaining());
        assertNull(g.peekInventory());
    }

    @Test
    void mostUrgentSurvivorIsAlwaysTheMinimum() throws MapValidationException {
        Game g = new Game(load("ilha-grande.json"));
        for (int i = 0; i < 6 && !g.isOver(); i++) {
            Survivor urgent = g.getMostUrgentSurvivor();
            int min = Integer.MAX_VALUE;
            for (Survivor s : g.getAllSurvivors()) {
                if (s.isAvailable()) {
                    min = Math.min(min, s.getTurnsRemaining());
                }
            }
            if (urgent == null) {
                assertEquals(Integer.MAX_VALUE, min);
            } else {
                assertEquals(min, urgent.getTurnsRemaining());
            }
            g.consult();
        }
    }

    @Test
    void eventsAreAppliedIgnoredAndSufferedAsSpecified() throws MapValidationException {
        Game g = new Game(load("ilha-grande.json"));
        g.consult(); // 1
        g.consult(); // 2
        g.consult(); // 3: mercado-mina +50% (4 -> 6)
        assertEquals(6, g.getMap().findTrail(loc(g, "mercado"), loc(g, "mina")).getCost());
        g.consult(); // 4
        assertFalse(loc(g, "mina").isKnown());
        g.consult(); // 5: cria aldeia-mina
        assertNotNull(g.getMap().findActiveTrail(loc(g, "aldeia"), loc(g, "mina")));
        g.consult(); // 6: bloqueia mina-planalto
        g.consult(); // 7
        g.consult(); // 8: mina-heliporto 8 -> 12
        assertEquals(12, g.getMap().findTrail(loc(g, "mina"), loc(g, "heliporto")).getCost());
        g.consult(); // 9: bloquear mina-planalto outra vez -> ignorado
        assertFalse(g.getLastTurnEvents().iterator().next().isApplied());
        assertEquals(0, g.getSufferedEvents().size(), "o jogador ficou sempre no Porto");
    }

    @Test
    void eventOnTrailAtPlayerLocationIsSufferedAndPenalized() throws MapValidationException {
        GameMap map = MapLoader.load("{\"tempoInicial\": 10, \"partida\": \"a\", \"extracao\": \"c\","
                + "\"locais\": [{\"id\": \"a\"}, {\"id\": \"b\"}, {\"id\": \"c\"}],"
                + "\"caminhos\": [{\"origem\": \"a\", \"destino\": \"b\", \"custo\": 2},"
                + "{\"origem\": \"b\", \"destino\": \"c\", \"custo\": 2}],"
                + "\"eventos\": [{\"turno\": 1, \"tipo\": \"AUMENTAR_CUSTO\", \"origem\": \"a\", \"destino\": \"b\", \"percentagem\": 100}]}");
        Game g = new Game(map);
        g.consult();
        assertEquals(1, g.getSufferedEvents().size());
        assertEquals(-3, g.getFinalScore());
        assertEquals(4, map.findTrail(loc(g, "a"), loc(g, "b")).getCost());
    }

    @Test
    void closestVisitedKeepsCostFromTheMomentOfTheVisit() throws MapValidationException {
        Game g = new Game(load("figura1.json"));
        assertEquals("praia", g.getClosestVisitedToExtraction().getLocation().getId());
        assertEquals(10, g.getClosestVisitedToExtraction().getCost());
        g.move(loc(g, "vila"));
        g.confirmMove();
        assertEquals("vila", g.getClosestVisitedToExtraction().getLocation().getId());
        assertEquals(9, g.getClosestVisitedToExtraction().getCost());
    }

    @Test
    void knownOnlyRouteIgnoresUnknownLocations() throws MapValidationException {
        Game g = new Game(load("figura1.json"));
        assertNull(g.findRoute(loc(g, "extracao"), true), "a extração ainda é desconhecida");
        assertNotNull(g.findRoute(loc(g, "extracao"), false));
        g.move(loc(g, "vila"));
        g.confirmMove();
        g.move(loc(g, "caverna"));
        g.confirmMove();
        assertEquals(4, g.findRoute(loc(g, "extracao"), true).getCost());
    }

    @Test
    void defeatWhenTimeRunsOut() throws MapValidationException {
        GameMap map = load("figura1.json");
        map.setInitialTime(3);
        Game g = new Game(map);
        g.move(loc(g, "vila"));
        g.confirmMove();
        assertEquals(GameStatus.DEFEAT, g.getStatus());
        assertFalse(g.consult().isSuccess(), "depois do fim não há mais ações");
    }

    @Test
    void defeatWhenTrappedWithoutFutureEvents() throws MapValidationException {
        GameMap map = MapLoader.load("{\"tempoInicial\": 3, \"partida\": \"a\", \"extracao\": \"b\","
                + "\"locais\": [{\"id\": \"a\"}, {\"id\": \"b\"}],"
                + "\"caminhos\": [{\"origem\": \"a\", \"destino\": \"b\", \"custo\": 5}]}");
        Game g = new Game(map);
        assertFalse(g.isOver(), "o jogador ainda escolhe a primeira ação");
        g.consult();
        assertEquals(GameStatus.DEFEAT, g.getStatus());
    }

    @Test
    void decisionsAreRecordedInChronologicalOrder() throws Exception {
        Game g = new Game(load("ilha-grande.json"));
        g.pickUp(null);
        g.move(loc(g, "aldeia"));
        g.undoMove();
        g.move(loc(g, "farol"));
        g.confirmMove();
        g.consult();
        int expectedTurn = 1;
        for (Decision d : g.getDecisions()) {
            assertEquals(expectedTurn++, d.getTurn());
        }
        assertEquals(3, g.getDecisions().size(), "o movimento desfeito não fica no histórico");
        assertEquals(ActionType.PICK_UP, g.getDecisions().first().getType());
        assertEquals(ActionType.CONSULT, g.getDecisions().last().getType());
    }

    @Test
    void agentFinishesBothSampleMapsWithVictory() throws MapValidationException {
        for (String name : new String[]{"figura1.json", "ilha-grande.json"}) {
            Game g = new Game(load(name));
            SimpleAgent agent = new SimpleAgent();
            int guard = 0;
            while (!g.isOver() && guard++ < 1000) {
                agent.playTurn(g);
            }
            assertEquals(GameStatus.VICTORY, g.getStatus(), name);
            assertTrue(g.getTimeRemaining() >= 0);
        }
    }
}
