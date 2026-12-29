package pt.ipp.estg.json;

/**
 * Texto JSON.
 */
public class JsonString extends JsonValue {

    private final String value;

    /**
     * Cria um texto JSON.
     *
     * @param value o texto (não nulo)
     */
    public JsonString(String value) {
        if (value == null) {
            throw new IllegalArgumentException("value cannot be null");
        }
        this.value = value;
    }

    /**
     * Devolve o texto.
     *
     * @return o texto
     */
    public String getValue() {
        return value;
    }

    @Override
    public Type getType() {
        return Type.STRING;
    }

    @Override
    protected void write(StringBuilder sb, int indent) {
        writeEscaped(sb, value);
    }

    /**
     * Escreve um texto entre aspas, escapando os caracteres especiais.
     *
     * @param sb destino
     * @param s texto
     */
    static void writeEscaped(StringBuilder sb, String s) {
        sb.append('"');
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"':
                    sb.append("\\\"");
                    break;
                case '\\':
                    sb.append("\\\\");
                    break;
                case '\n':
                    sb.append("\\n");
                    break;
                case '\r':
                    sb.append("\\r");
                    break;
                case '\t':
                    sb.append("\\t");
                    break;
                case '\b':
                    sb.append("\\b");
                    break;
                case '\f':
                    sb.append("\\f");
                    break;
                default:
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
            }
        }
        sb.append('"');
    }
}
