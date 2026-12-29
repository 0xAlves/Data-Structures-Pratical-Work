package pt.ipp.estg.json;

/**
 * Erro de sintaxe ao ler um texto JSON. Indica a linha e a coluna onde o erro
 * foi detetado.
 */
public class JsonParseException extends Exception {

    private final int line;
    private final int column;

    /**
     * Cria a exceção.
     *
     * @param message descrição do erro
     * @param line linha (a partir de 1)
     * @param column coluna (a partir de 1)
     */
    public JsonParseException(String message, int line, int column) {
        super("linha " + line + ", coluna " + column + ": " + message);
        this.line = line;
        this.column = column;
    }

    /**
     * Linha do erro.
     *
     * @return a linha (a partir de 1)
     */
    public int getLine() {
        return line;
    }

    /**
     * Coluna do erro.
     *
     * @return a coluna (a partir de 1)
     */
    public int getColumn() {
        return column;
    }
}
