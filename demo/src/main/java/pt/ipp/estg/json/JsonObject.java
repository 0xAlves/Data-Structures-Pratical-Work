package pt.ipp.estg.json;

import datastructures.implementations.lists.ArrayUnorderedList;
import java.util.Iterator;

/**
 * Objeto JSON: conjunto de pares chave/valor que mantém a ordem de inserção
 * (guardados numa {@link ArrayUnorderedList} do grupo).
 */
public class JsonObject extends JsonValue {

    /**
     * Par chave/valor.
     */
    private static final class Member {

        private final String key;
        private JsonValue value;

        Member(String key, JsonValue value) {
            this.key = key;
            this.value = value;
        }
    }

    /**
     * Membros do objeto, por ordem de inserção.
     */
    private final ArrayUnorderedList<Member> members = new ArrayUnorderedList<>();

    @Override
    public Type getType() {
        return Type.OBJECT;
    }

    /**
     * Procura o membro com a chave indicada.
     *
     * @param key a chave
     * @return o membro ou null
     */
    private Member find(String key) {
        for (Member m : members) {
            if (m.key.equals(key)) {
                return m;
            }
        }
        return null;
    }

    /**
     * Define o valor associado à chave (substitui se já existir).
     *
     * @param key a chave
     * @param value o valor ({@code null} é guardado como JSON null)
     * @return este objeto (para encadear chamadas)
     */
    public JsonObject put(String key, JsonValue value) {
        JsonValue v = value == null ? JsonNull.INSTANCE : value;
        Member existing = find(key);
        if (existing != null) {
            existing.value = v;
        } else {
            members.addToRear(new Member(key, v));
        }
        return this;
    }

    /**
     * Define um valor de texto.
     *
     * @param key a chave
     * @param value o texto (null → JSON null)
     * @return este objeto
     */
    public JsonObject put(String key, String value) {
        return put(key, value == null ? JsonNull.INSTANCE : new JsonString(value));
    }

    /**
     * Define um valor numérico inteiro.
     *
     * @param key a chave
     * @param value o número
     * @return este objeto
     */
    public JsonObject put(String key, long value) {
        return put(key, new JsonNumber(value));
    }

    /**
     * Define um valor numérico decimal.
     *
     * @param key a chave
     * @param value o número
     * @return este objeto
     */
    public JsonObject put(String key, double value) {
        return put(key, new JsonNumber(value));
    }

    /**
     * Define um valor booleano.
     *
     * @param key a chave
     * @param value o booleano
     * @return este objeto
     */
    public JsonObject put(String key, boolean value) {
        return put(key, JsonBoolean.of(value));
    }

    /**
     * Devolve o valor associado à chave.
     *
     * @param key a chave
     * @return o valor, ou {@code null} (Java) se a chave não existir
     */
    public JsonValue get(String key) {
        Member m = find(key);
        return m == null ? null : m.value;
    }

    /**
     * Indica se a chave existe.
     *
     * @param key a chave
     * @return true se existir
     */
    public boolean has(String key) {
        return find(key) != null;
    }

    /**
     * Número de membros.
     *
     * @return o número de pares chave/valor
     */
    public int size() {
        return members.size();
    }

    /**
     * Iterador sobre as chaves, por ordem de inserção.
     *
     * @return iterador de chaves
     */
    public Iterator<String> keys() {
        ArrayUnorderedList<String> keys = new ArrayUnorderedList<>();
        for (Member m : members) {
            keys.addToRear(m.key);
        }
        return keys.iterator();
    }

    @Override
    protected void write(StringBuilder sb, int indent) {
        if (members.isEmpty()) {
            sb.append("{}");
            return;
        }
        sb.append("{\n");
        int i = 0;
        for (Member m : members) {
            indent(sb, indent + 1);
            JsonString.writeEscaped(sb, m.key);
            sb.append(": ");
            m.value.write(sb, indent + 1);
            if (++i < members.size()) {
                sb.append(',');
            }
            sb.append('\n');
        }
        indent(sb, indent);
        sb.append('}');
    }
}
