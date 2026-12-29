package pt.ipp.estg.model;

/**
 * Tipos de recurso implementados e respetivo efeito (os valores numéricos
 * estão em {@link GameRules}).
 *
 * <ul>
 * <li><b>AGUA</b> — devolve tempo ao jogador
 * ({@link GameRules#getWaterTimeBonus()}, por omissão +5).</li>
 * <li><b>CORDA</b> — reduz numa percentagem o custo do próximo movimento
 * ({@link GameRules#getRopeDiscountPercent()}, por omissão 50%). A redução é
 * aplicada antes de verificar se há tempo suficiente.</li>
 * <li><b>KIT_MEDICO</b> — aumenta a urgência do sobrevivente disponível mais
 * urgente no local atual ({@link GameRules#getMedkitExtraTurns()}, por omissão
 * +3 turnos).</li>
 * </ul>
 */
public enum ResourceType {

    /**
     * Água: devolve tempo.
     */
    AGUA("Água"),
    /**
     * Corda: reduz o custo do próximo movimento.
     */
    CORDA("Corda"),
    /**
     * Kit médico: dá mais turnos a um sobrevivente do local atual.
     */
    KIT_MEDICO("Kit médico");

    private final String displayName;

    ResourceType(String displayName) {
        this.displayName = displayName;
    }

    /**
     * @return o nome a mostrar
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Converte o nome usado no JSON (ex.: "KIT_MEDICO") no tipo.
     *
     * @param name o nome
     * @return o tipo, ou null se não existir
     */
    public static ResourceType fromName(String name) {
        if (name == null) {
            return null;
        }
        for (ResourceType t : values()) {
            if (t.name().equalsIgnoreCase(name.trim())) {
                return t;
            }
        }
        return null;
    }

    /**
     * Lista os nomes válidos, para mensagens de erro.
     *
     * @return ex.: "AGUA, CORDA, KIT_MEDICO"
     */
    public static String validNames() {
        StringBuilder sb = new StringBuilder();
        for (ResourceType t : values()) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(t.name());
        }
        return sb.toString();
    }
}
