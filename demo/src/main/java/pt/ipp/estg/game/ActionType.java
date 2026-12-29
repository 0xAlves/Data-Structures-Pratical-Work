package pt.ipp.estg.game;

/**
 * Tipos de ação que o jogador pode executar num turno (exatamente uma por
 * turno).
 */
public enum ActionType {
    /**
     * Mover-se para um local adjacente.
     */
    MOVE("MOVER"),
    /**
     * Resgatar um sobrevivente no local atual.
     */
    RESCUE("RESGATAR"),
    /**
     * Apanhar um recurso no local atual (sem custo).
     */
    PICK_UP("APANHAR_RECURSO"),
    /**
     * Usar o último recurso apanhado.
     */
    USE_RESOURCE("USAR_RECURSO"),
    /**
     * Consultar os locais conhecidos (sem custo; serve também para "deixar
     * passar" um turno).
     */
    CONSULT("CONSULTAR");

    private final String jsonName;

    ActionType(String jsonName) {
        this.jsonName = jsonName;
    }

    /**
     * @return o nome usado no JSON (formato do visualizador)
     */
    public String getJsonName() {
        return jsonName;
    }
}
