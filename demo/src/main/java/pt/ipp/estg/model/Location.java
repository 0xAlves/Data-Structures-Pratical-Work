package pt.ipp.estg.model;

import datastructures.exceptions.ElementNotFoundException;
import datastructures.exceptions.EmptyCollectionException;
import datastructures.implementations.lists.ArrayUnorderedList;

/**
 * Local da ilha (vértice do mapa).
 *
 * <p>
 * Guarda os sobreviventes e os recursos presentes no local, e o conhecimento
 * que o jogador tem dele: <b>visitado</b> (já lá esteve) ou <b>conhecido</b>
 * (adjacente a um local visitado). Dois locais são iguais se tiverem o mesmo
 * identificador.</p>
 */
public class Location {

    private final String id;
    private String name;
    private String description;
    private double x;
    private double y;
    private boolean hasCoordinates;
    private boolean visited;
    private boolean known;
    private final ArrayUnorderedList<Survivor> survivors;
    private final ArrayUnorderedList<Resource> resources;

    /**
     * Cria um local.
     *
     * @param id identificador único (letras, dígitos, '_' ou '-')
     * @param name nome a mostrar (se vazio, usa o id)
     * @param description descrição (pode ser vazia)
     */
    public Location(String id, String name, String description) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("O identificador do local é obrigatório");
        }
        this.id = id;
        this.name = (name == null || name.isEmpty()) ? id : name;
        this.description = description == null ? "" : description;
        this.survivors = new ArrayUnorderedList<>();
        this.resources = new ArrayUnorderedList<>();
    }

    /**
     * @return o identificador
     */
    public String getId() {
        return id;
    }

    /**
     * @return o nome
     */
    public String getName() {
        return name;
    }

    /**
     * @param name o novo nome
     */
    public void setName(String name) {
        this.name = (name == null || name.isEmpty()) ? id : name;
    }

    /**
     * @return a descrição
     */
    public String getDescription() {
        return description;
    }

    /**
     * @param description a nova descrição
     */
    public void setDescription(String description) {
        this.description = description == null ? "" : description;
    }

    /**
     * Define as coordenadas de desenho (usadas pelo visualizador).
     *
     * @param x posição horizontal (0..1000)
     * @param y posição vertical (0..600)
     */
    public void setCoordinates(double x, double y) {
        this.x = x;
        this.y = y;
        this.hasCoordinates = true;
    }

    /**
     * @return true se o local tiver coordenadas definidas
     */
    public boolean hasCoordinates() {
        return hasCoordinates;
    }

    /**
     * @return coordenada x
     */
    public double getX() {
        return x;
    }

    /**
     * @return coordenada y
     */
    public double getY() {
        return y;
    }

    /**
     * @return true se o jogador já esteve neste local
     */
    public boolean isVisited() {
        return visited;
    }

    /**
     * Marca o local como visitado (e, por consequência, conhecido).
     */
    public void markVisited() {
        this.visited = true;
        this.known = true;
    }

    /**
     * @return true se o jogador conhece o local (visitado ou adjacente a um
     * visitado)
     */
    public boolean isKnown() {
        return known;
    }

    /**
     * Marca o local como conhecido.
     */
    public void markKnown() {
        this.known = true;
    }

    /**
     * Estado de conhecimento no formato do visualizador.
     *
     * @return "VISITADO", "CONHECIDO" ou "DESCONHECIDO"
     */
    public String getKnowledgeState() {
        if (visited) {
            return "VISITADO";
        }
        return known ? "CONHECIDO" : "DESCONHECIDO";
    }

    /**
     * @return lista dos sobreviventes deste local (todos os estados)
     */
    public ArrayUnorderedList<Survivor> getSurvivors() {
        return survivors;
    }

    /**
     * @return lista dos recursos ainda por apanhar neste local
     */
    public ArrayUnorderedList<Resource> getResources() {
        return resources;
    }

    /**
     * Acrescenta um sobrevivente a este local.
     *
     * @param survivor o sobrevivente
     */
    public void addSurvivor(Survivor survivor) {
        survivors.addToRear(survivor);
    }

    /**
     * Acrescenta um recurso a este local.
     *
     * @param resource o recurso
     */
    public void addResource(Resource resource) {
        resources.addToRear(resource);
    }

    /**
     * Retira um recurso deste local (quando o jogador o apanha).
     *
     * @param resource o recurso
     * @return true se o recurso estava no local
     */
    public boolean removeResource(Resource resource) {
        try {
            resources.remove(resource);
            return true;
        } catch (EmptyCollectionException | ElementNotFoundException ex) {
            return false;
        }
    }

    /**
     * Devolve o sobrevivente disponível com menos turnos restantes neste local.
     *
     * @return o sobrevivente, ou null se não houver nenhum disponível
     */
    public Survivor getMostUrgentAvailableSurvivor() {
        Survivor best = null;
        for (Survivor s : survivors) {
            if (s.isAvailable() && (best == null || s.getTurnsRemaining() < best.getTurnsRemaining())) {
                best = s;
            }
        }
        return best;
    }

    /**
     * Indica se há algum sobrevivente disponível neste local.
     *
     * @return true se houver
     */
    public boolean hasAvailableSurvivors() {
        return getMostUrgentAvailableSurvivor() != null;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Location)) {
            return false;
        }
        return id.equals(((Location) obj).id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return name;
    }
}
