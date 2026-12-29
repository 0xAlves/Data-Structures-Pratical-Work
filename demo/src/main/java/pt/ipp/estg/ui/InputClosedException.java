package pt.ipp.estg.ui;

/**
 * Lançada quando a entrada padrão termina (ex.: fim de ficheiro), para que a
 * aplicação termine de forma ordenada.
 */
public class InputClosedException extends RuntimeException {

    /**
     * Cria a exceção.
     */
    public InputClosedException() {
        super("A entrada terminou.");
    }
}
