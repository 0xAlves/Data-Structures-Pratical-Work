package pt.ipp.estg.json;

/**
 * Valor JSON genérico (objeto, lista, texto, número, booleano ou null).
 *
 * <p>
 * O grupo implementou o seu próprio leitor/escritor de JSON para que o
 * projeto não dependa de bibliotecas externas que internamente usam as
 * coleções do Java ({@code HashMap}, {@code ArrayList}, ...): todos os valores
 * compostos usam as estruturas de dados do grupo.</p>
 */
public abstract class JsonValue {

    /**
     * Tipos possíveis de um valor JSON.
     */
    public enum Type {
        /**
         * Objeto {@code { ... }}.
         */
        OBJECT("objeto"),
        /**
         * Lista {@code [ ... ]}.
         */
        ARRAY("lista"),
        /**
         * Texto entre aspas.
         */
        STRING("texto"),
        /**
         * Número.
         */
        NUMBER("número"),
        /**
         * {@code true} ou {@code false}.
         */
        BOOLEAN("booleano"),
        /**
         * {@code null}.
         */
        NULL("null");

        private final String description;

        Type(String description) {
            this.description = description;
        }

        /**
         * Nome do tipo em português, usado nas mensagens de erro.
         *
         * @return descrição do tipo
         */
        public String getDescription() {
            return description;
        }
    }

    /**
     * Devolve o tipo deste valor.
     *
     * @return o tipo
     */
    public abstract Type getType();

    /**
     * Escreve este valor em formato JSON indentado.
     *
     * @param sb destino
     * @param indent nível de indentação atual
     */
    protected abstract void write(StringBuilder sb, int indent);

    /**
     * Converte o valor para texto JSON indentado (2 espaços).
     *
     * @return o texto JSON
     */
    public String toJson() {
        StringBuilder sb = new StringBuilder();
        write(sb, 0);
        return sb.toString();
    }

    /**
     * Acrescenta a indentação correspondente ao nível.
     *
     * @param sb destino
     * @param indent nível
     */
    protected static void indent(StringBuilder sb, int indent) {
        for (int i = 0; i < indent; i++) {
            sb.append("  ");
        }
    }

    @Override
    public String toString() {
        return toJson();
    }
}
