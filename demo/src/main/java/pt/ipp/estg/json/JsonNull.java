package pt.ipp.estg.json;

/**
 * Valor JSON {@code null} (instância única).
 */
public final class JsonNull extends JsonValue {

    /**
     * A única instância.
     */
    public static final JsonNull INSTANCE = new JsonNull();

    private JsonNull() {
    }

    @Override
    public Type getType() {
        return Type.NULL;
    }

    @Override
    protected void write(StringBuilder sb, int indent) {
        sb.append("null");
    }
}
