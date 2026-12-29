package pt.ipp.estg.ui;

import datastructures.implementations.lists.ArrayUnorderedList;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import pt.ipp.estg.io.MapLoader;
import pt.ipp.estg.io.MapValidationException;
import pt.ipp.estg.io.MapWriter;
import pt.ipp.estg.model.GameMap;
import pt.ipp.estg.model.GameRules;
import pt.ipp.estg.model.HazardEvent;
import pt.ipp.estg.model.Location;
import pt.ipp.estg.model.Resource;
import pt.ipp.estg.model.ResourceType;
import pt.ipp.estg.model.Survivor;
import pt.ipp.estg.model.Trail;

/**
 * Modo de criação/edição de mapas: permite construir um mapa novo (ou editar
 * um existente) com locais, caminhos, sobreviventes, recursos e eventos, e
 * guardá-lo em JSON. Antes de guardar, o mapa é validado exatamente com as
 * mesmas regras usadas na importação.
 */
public class MapEditor {

    private final ConsoleInput in;
    private final PrintStream out;
    private final AppSettings settings;
    private GameMap map;
    private boolean dirty;

    /**
     * Cria o editor.
     *
     * @param in leitor
     * @param out destino
     * @param settings configuração
     */
    public MapEditor(ConsoleInput in, PrintStream out, AppSettings settings) {
        this.in = in;
        this.out = out;
        this.settings = settings;
    }

    /**
     * Abre o editor (pergunta se é para criar um mapa novo ou editar um
     * existente).
     */
    public void run() {
        out.println("\n=== EDITOR DE MAPAS ===");
        out.println("  1. Criar mapa novo");
        out.println("  2. Editar mapa existente");
        out.println("  0. Voltar");
        int option = in.readInt("> ", 0, 2);
        if (option == 0) {
            return;
        }
        if (option == 1) {
            String name = in.readNonEmpty("Nome do mapa: ");
            int time = in.readInt("Tempo inicial (orçamento de tempo): ", 1, 1_000_000);
            map = new GameMap(name, time);
        } else {
            Path file = Menus.chooseMapFile(in, out, settings);
            if (file == null) {
                return;
            }
            map = Menus.loadMap(file, out);
            if (map == null) {
                return;
            }
        }
        dirty = option == 1;
        editLoop();
    }

    private void editLoop() {
        while (true) {
            out.println("\n--- Editor: " + map + " ---");
            out.println("Partida: " + name(map.getStart()) + " | Extração: " + name(map.getExtraction())
                    + " | Tempo inicial: " + map.getInitialTime());
            out.println("  1. Alterar nome e tempo inicial      9. Remover evento");
            out.println("  2. Adicionar local                  10. Definir ponto de partida");
            out.println("  3. Adicionar caminho                11. Definir ponto de extração");
            out.println("  4. Alterar custo de um caminho      12. Alterar regras (valores numéricos)");
            out.println("  5. Remover caminho                  13. Remover local");
            out.println("  6. Adicionar sobrevivente           14. Ver mapa");
            out.println("  7. Adicionar recurso                15. Validar");
            out.println("  8. Adicionar evento de perigo       16. Guardar em JSON");
            out.println("  0. Sair do editor");
            int option = in.readInt("> ", 0, 16);
            switch (option) {
                case 1:
                    map.setName(in.readNonEmpty("Nome do mapa: "));
                    map.setInitialTime(in.readInt("Tempo inicial: ", 1, 1_000_000));
                    dirty = true;
                    break;
                case 2:
                    addLocation();
                    break;
                case 3:
                    addTrail();
                    break;
                case 4:
                    changeTrailCost();
                    break;
                case 5:
                    removeTrail();
                    break;
                case 6:
                    addSurvivor();
                    break;
                case 7:
                    addResource();
                    break;
                case 8:
                    addEvent();
                    break;
                case 9:
                    removeEvent();
                    break;
                case 10:
                    setStartOrExtraction(true);
                    break;
                case 11:
                    setStartOrExtraction(false);
                    break;
                case 12:
                    editRules();
                    break;
                case 13:
                    removeLocation();
                    break;
                case 14:
                    printMap();
                    break;
                case 15:
                    validate(true);
                    break;
                case 16:
                    save();
                    break;
                case 0:
                    if (!dirty || in.readYesNo("Há alterações por guardar. Sair mesmo assim?")) {
                        return;
                    }
                    break;
                default:
                    break;
            }
        }
    }

    private static String name(Location l) {
        return l == null ? "(não definido)" : l.getName() + " [" + l.getId() + "]";
    }

    private String readNewId(String prompt) {
        while (true) {
            String id = in.readNonEmpty(prompt);
            if (!MapLoader.isValidId(id)) {
                out.println("  O id só pode ter letras (sem acentos), dígitos, '_' ou '-'.");
            } else {
                return id;
            }
        }
    }

    private Location chooseLocation(String title) {
        return Menus.choose(in, out, title, map.getLocations(), l -> l.getName() + " [" + l.getId() + "]");
    }

    private void addLocation() {
        String id = readNewId("Id do local (ex.: vila): ");
        if (map.getLocation(id) != null) {
            out.println("! Já existe um local com esse id.");
            return;
        }
        String name = in.readLine("Nome (Enter = id): ");
        String description = in.readLine("Descrição (opcional): ");
        Location location = new Location(id, name, description);
        if (in.readYesNo("Definir coordenadas para o visualizador?")) {
            int x = in.readInt("x (0..1000): ", 0, 1000);
            int y = in.readInt("y (0..600): ", 0, 600);
            location.setCoordinates(x, y);
        }
        map.addLocation(location);
        dirty = true;
        out.println("Local '" + location.getName() + "' adicionado.");
    }

    private void addTrail() {
        if (map.getLocations().size() < 2) {
            out.println("! São precisos pelo menos 2 locais.");
            return;
        }
        Location a = chooseLocation("Origem:");
        if (a == null) {
            return;
        }
        Location b = chooseLocation("Destino:");
        if (b == null) {
            return;
        }
        if (a.equals(b)) {
            out.println("! A origem e o destino têm de ser diferentes.");
            return;
        }
        if (map.findTrail(a, b) != null) {
            out.println("! Já existe um caminho entre esses locais.");
            return;
        }
        int cost = in.readInt("Custo em tempo (>= 1): ", 1, 1_000_000);
        map.addTrail(a, b, cost, false);
        dirty = true;
        out.println("Caminho " + a.getName() + " <-> " + b.getName() + " adicionado.");
    }

    private void changeTrailCost() {
        Trail t = Menus.choose(in, out, "Caminho:", map.getTrails(), Trail::toString);
        if (t != null) {
            map.setTrailCost(t, in.readInt("Novo custo (>= 1): ", 1, 1_000_000));
            dirty = true;
        }
    }

    private void removeTrail() {
        Trail t = Menus.choose(in, out, "Remover caminho:", map.getTrails(), Trail::toString);
        if (t != null) {
            map.removeTrail(t);
            dirty = true;
            out.println("Caminho removido.");
        }
    }

    private void addSurvivor() {
        Location l = chooseLocation("Local do sobrevivente:");
        if (l == null) {
            return;
        }
        String id = readNewId("Id do sobrevivente (ex.: s1): ");
        if (map.findSurvivor(id) != null) {
            out.println("! Já existe um sobrevivente com esse id.");
            return;
        }
        String name = in.readLine("Nome (Enter = id): ");
        int urgency = in.readInt("Urgência (turnos que pode esperar, >= 1): ", 1, 1_000_000);
        int value = in.readInt("Valor em pontos (>= 0): ", 0, 1_000_000);
        l.addSurvivor(new Survivor(id, name, l, urgency, value));
        dirty = true;
        out.println("Sobrevivente adicionado em " + l.getName() + ".");
    }

    private void addResource() {
        Location l = chooseLocation("Local do recurso:");
        if (l == null) {
            return;
        }
        String id = readNewId("Id do recurso (ex.: agua1): ");
        if (map.findResource(id) != null) {
            out.println("! Já existe um recurso com esse id.");
            return;
        }
        ArrayUnorderedList<ResourceType> types = new ArrayUnorderedList<>();
        for (ResourceType t : ResourceType.values()) {
            types.addToRear(t);
        }
        ResourceType type = Menus.choose(in, out, "Tipo:", types, ResourceType::getDisplayName);
        if (type == null) {
            return;
        }
        String description = in.readLine("Descrição (Enter = " + type.getDisplayName() + "): ");
        l.addResource(new Resource(id, type, description));
        dirty = true;
        out.println("Recurso adicionado em " + l.getName() + ".");
    }

    private void addEvent() {
        if (map.getLocations().size() < 2) {
            out.println("! São precisos pelo menos 2 locais.");
            return;
        }
        int turn = in.readInt("Turno em que ocorre (>= 1): ", 1, 1_000_000);
        ArrayUnorderedList<HazardEvent.Type> types = new ArrayUnorderedList<>();
        for (HazardEvent.Type t : HazardEvent.Type.values()) {
            types.addToRear(t);
        }
        HazardEvent.Type type = Menus.choose(in, out, "Tipo de evento:", types, HazardEvent.Type::getJsonName);
        if (type == null) {
            return;
        }
        Location a = chooseLocation("Origem do caminho afetado:");
        if (a == null) {
            return;
        }
        Location b = chooseLocation("Destino do caminho afetado:");
        if (b == null) {
            return;
        }
        if (a.equals(b)) {
            out.println("! A origem e o destino têm de ser diferentes.");
            return;
        }
        int percentage = 0;
        int cost = 0;
        if (type == HazardEvent.Type.INCREASE_COST) {
            percentage = in.readInt("Percentagem de aumento (>= 1): ", 1, 1_000_000);
        } else if (type == HazardEvent.Type.CREATE_TRAIL) {
            cost = in.readInt("Custo do novo caminho (>= 1): ", 1, 1_000_000);
        }
        map.addEvent(new HazardEvent(turn, type, a.getId(), b.getId(), percentage, cost));
        dirty = true;
        out.println("Evento adicionado.");
    }

    private void removeEvent() {
        HazardEvent e = Menus.choose(in, out, "Remover evento:", map.getEvents(), HazardEvent::toString);
        if (e != null) {
            map.removeEvent(e);
            dirty = true;
        }
    }

    private void setStartOrExtraction(boolean start) {
        Location l = chooseLocation(start ? "Ponto de partida:" : "Ponto de extração:");
        if (l == null) {
            return;
        }
        if (start) {
            map.setStart(l);
        } else {
            map.setExtraction(l);
        }
        dirty = true;
    }

    private void editRules() {
        GameRules r = map.getRules();
        out.println("Enter mantém o valor atual.");
        r.setRescueCost(in.readIntOrDefault("Custo do resgate [" + r.getRescueCost() + "]: ", 0, 1_000_000,
                r.getRescueCost()));
        r.setWaterTimeBonus(in.readIntOrDefault("Tempo devolvido pela água [" + r.getWaterTimeBonus() + "]: ", 0,
                1_000_000, r.getWaterTimeBonus()));
        r.setRopeDiscountPercent(in.readIntOrDefault("Desconto da corda em % [" + r.getRopeDiscountPercent()
                + "]: ", 0, 100, r.getRopeDiscountPercent()));
        r.setMedkitExtraTurns(in.readIntOrDefault("Turnos extra do kit médico [" + r.getMedkitExtraTurns() + "]: ",
                0, 1_000_000, r.getMedkitExtraTurns()));
        r.setUnusedResourceValue(in.readIntOrDefault("Pontos por recurso não usado [" + r.getUnusedResourceValue()
                + "]: ", 0, 1_000_000, r.getUnusedResourceValue()));
        r.setEventPenalty(in.readIntOrDefault("Penalização por evento sofrido [" + r.getEventPenalty() + "]: ", 0,
                1_000_000, r.getEventPenalty()));
        dirty = true;
    }

    private void removeLocation() {
        Location l = chooseLocation("Remover local (e os caminhos/eventos que o referem):");
        if (l != null && in.readYesNo("Remover '" + l.getName() + "'?")) {
            map.removeLocation(l);
            dirty = true;
        }
    }

    private void printMap() {
        out.println("Locais:");
        for (Location l : map.getLocations()) {
            out.println("  - " + l.getName() + " [" + l.getId() + "]"
                    + (l.getDescription().isEmpty() ? "" : ": " + l.getDescription()));
            for (Survivor s : l.getSurvivors()) {
                out.println("      sobrevivente " + s.getId() + ": " + s.getName() + " (urgência "
                        + s.getInitialUrgency() + ", valor " + s.getValue() + ")");
            }
            for (Resource r : l.getResources()) {
                out.println("      recurso " + r.getId() + ": " + r.getType().getDisplayName());
            }
        }
        out.println("Caminhos:");
        for (Trail t : map.getTrails()) {
            out.println("  - " + t);
        }
        out.println("Eventos:");
        for (HazardEvent e : map.getEvents()) {
            out.println("  - " + e);
        }
    }

    /**
     * Valida o mapa convertendo-o para JSON e voltando a lê-lo com o
     * {@link MapLoader}: garante que o que se guarda pode ser carregado.
     *
     * @param verbose mostrar mensagem de sucesso
     * @return true se for válido
     */
    private boolean validate(boolean verbose) {
        try {
            MapLoader.load(MapWriter.toJson(map).toJson());
            if (map.getStart() != null && map.getExtraction() != null
                    && map.getNetwork().shortestPathWeight(map.getStart(), map.getExtraction())
                    == Double.POSITIVE_INFINITY) {
                out.println("Aviso: no mapa original não há caminho entre a partida e a extração "
                        + "(só um evento CRIAR_CAMINHO o poderá abrir).");
            }
            if (verbose) {
                out.println("O mapa é válido.");
            }
            return true;
        } catch (MapValidationException ex) {
            out.println(ex.getMessage());
            return false;
        }
    }

    private void save() {
        if (!validate(false)) {
            out.println("! Corrija os erros antes de guardar.");
            return;
        }
        String fileName = in.readNonEmpty("Nome do ficheiro (ex.: o-meu-mapa.json; sem pasta = pasta '"
                + settings.getMapsFolder() + "'): ");
        if (!fileName.toLowerCase().endsWith(".json")) {
            fileName += ".json";
        }
        Path file = Paths.get(fileName);
        if (file.getParent() == null) {
            file = settings.getMapsFolder().resolve(fileName);
        }
        if (file.toFile().exists() && !in.readYesNo("O ficheiro já existe. Substituir?")) {
            return;
        }
        try {
            MapWriter.save(map, file);
            dirty = false;
            out.println("Mapa guardado em " + file);
        } catch (IOException ex) {
            out.println("ERRO ao guardar: " + ex.getMessage());
        }
    }
}
