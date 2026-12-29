package pt.ipp.estg.game;

/**
 * Resultado de uma tentativa de ação: se foi executada e uma mensagem para o
 * jogador. Uma ação falhada (ex.: tempo insuficiente) não gasta o turno.
 */
public final class ActionResult {

    private final boolean success;
    private final String message;

    private ActionResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    /**
     * Cria um resultado de sucesso.
     *
     * @param message mensagem
     * @return o resultado
     */
    public static ActionResult ok(String message) {
        return new ActionResult(true, message);
    }

    /**
     * Cria um resultado de falha.
     *
     * @param message motivo
     * @return o resultado
     */
    public static ActionResult fail(String message) {
        return new ActionResult(false, message);
    }

    /**
     * @return true se a ação foi executada
     */
    public boolean isSuccess() {
        return success;
    }

    /**
     * @return a mensagem
     */
    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return (success ? "OK: " : "FALHOU: ") + message;
    }
}
