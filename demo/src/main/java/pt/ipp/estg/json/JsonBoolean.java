package pt.ipp.estg.json;

/**
 * Booleano JSON ({@code true} / {@code false}).
 */
public final class JsonBoolean extends JsonValue {

    /**
     * Valor {@code true}.
     */
    public static final JsonBoolean TRUE = new JsonBoolean(true);

    /**
     * Valor {@code false}.
     */
    public static final JsonBoolean FALSE = new JsonBoolean(false);

    private final boolean value;

    private JsonBoolean(boolean value) {
        this.value = value;
    }

    /**
     * Devolve a instância correspondente ao valor.
     *
     * @param value o booleano
     * @return {@link #TRUE} ou {@link #FALSE}
     */
    public static JsonBoolean of(boolean value) {
        return value ? TRUE : FALSE;
    }

    /**
     * Devolve o valor.
     *
     * @return o booleano
     */
    public boolean getValue() {
        return value;
    }

    @Override
    public Type getType() {
        return Type.BOOLEAN;
    }

    @Override
    protected void write(StringBuilder sb, int indent) {
        sb.append(value);
    }
}
