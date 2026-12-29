package pt.ipp.estg.json;

import datastructures.implementations.lists.ArrayUnorderedList;
import java.util.Iterator;

/**
 * Lista JSON ({@code [ ... ]}), guardada numa {@link ArrayUnorderedList} do
 * grupo.
 */
public class JsonArray extends JsonValue implements Iterable<JsonValue> {

    /**
     * Elementos da lista, por ordem.
     */
    private final ArrayUnorderedList<JsonValue> elements = new ArrayUnorderedList<>();

    @Override
    public Type getType() {
        return Type.ARRAY;
    }

    /**
     * Acrescenta um valor ao fim da lista.
     *
     * @param value o valor ({@code null} → JSON null)
     * @return esta lista (para encadear chamadas)
     */
    public JsonArray add(JsonValue value) {
        elements.addToRear(value == null ? JsonNull.INSTANCE : value);
        return this;
    }

    /**
     * Acrescenta um texto ao fim da lista.
     *
     * @param value o texto
     * @return esta lista
     */
    public JsonArray add(String value) {
        return add(value == null ? JsonNull.INSTANCE : new JsonString(value));
    }

    /**
     * Acrescenta um número inteiro ao fim da lista.
     *
     * @param value o número
     * @return esta lista
     */
    public JsonArray add(long value) {
        return add(new JsonNumber(value));
    }

    /**
     * Número de elementos.
     *
     * @return o tamanho
     */
    public int size() {
        return elements.size();
    }

    /**
     * Indica se a lista está vazia.
     *
     * @return true se não tiver elementos
     */
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    @Override
    public Iterator<JsonValue> iterator() {
        return elements.iterator();
    }

    @Override
    protected void write(StringBuilder sb, int indent) {
        if (elements.isEmpty()) {
            sb.append("[]");
            return;
        }
        sb.append("[\n");
        int i = 0;
        for (JsonValue v : elements) {
            indent(sb, indent + 1);
            v.write(sb, indent + 1);
            if (++i < elements.size()) {
                sb.append(',');
            }
            sb.append('\n');
        }
        indent(sb, indent);
        sb.append(']');
    }
}
