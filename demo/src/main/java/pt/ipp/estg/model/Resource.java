package pt.ipp.estg.model;

/**
 * Recurso que pode ser apanhado num local e usado mais tarde.
 */
public class Resource {

    private final String id;
    private final ResourceType type;
    private final String description;

    /**
     * Cria um recurso.
     *
     * @param id identificador único
     * @param type tipo do recurso
     * @param description descrição (se vazia, usa o nome do tipo)
     */
    public Resource(String id, ResourceType type, String description) {
        if (id == null || id.isEmpty() || type == null) {
            throw new IllegalArgumentException("O recurso precisa de identificador e tipo");
        }
        this.id = id;
        this.type = type;
        this.description = (description == null || description.isEmpty()) ? type.getDisplayName() : description;
    }

    /**
     * @return o identificador
     */
    public String getId() {
        return id;
    }

    /**
     * @return o tipo
     */
    public ResourceType getType() {
        return type;
    }

    /**
     * @return a descrição
     */
    public String getDescription() {
        return description;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Resource)) {
            return false;
        }
        return id.equals(((Resource) obj).id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return description;
    }
}
