package pt.ipp.estg.model;

/**
 * Valores numéricos das regras definidas pelo grupo (o enunciado deixa-os em
 * aberto). Podem ser alterados por mapa, no bloco opcional {@code "regras"} do
 * JSON.
 *
 * <table border="1">
 * <caption>Valores por omissão</caption>
 * <tr><th>Regra</th><th>Valor</th></tr>
 * <tr><td>Custo do resgate</td><td>2 unidades de tempo</td></tr>
 * <tr><td>Água</td><td>+5 unidades de tempo</td></tr>
 * <tr><td>Corda</td><td>-50% no custo do próximo movimento (arredondado para
 * cima)</td></tr>
 * <tr><td>Kit médico</td><td>+3 turnos de urgência</td></tr>
 * <tr><td>Valor de cada recurso não usado</td><td>2 pontos</td></tr>
 * <tr><td>Penalização por evento sofrido</td><td>3 pontos</td></tr>
 * </table>
 */
public class GameRules {

    /**
     * Custo do resgate por omissão.
     */
    public static final int DEFAULT_RESCUE_COST = 2;
    /**
     * Tempo devolvido pela água por omissão.
     */
    public static final int DEFAULT_WATER_TIME_BONUS = 5;
    /**
     * Desconto da corda por omissão (%).
     */
    public static final int DEFAULT_ROPE_DISCOUNT_PERCENT = 50;
    /**
     * Turnos extra do kit médico por omissão.
     */
    public static final int DEFAULT_MEDKIT_EXTRA_TURNS = 3;
    /**
     * Valor de um recurso não usado por omissão.
     */
    public static final int DEFAULT_UNUSED_RESOURCE_VALUE = 2;
    /**
     * Penalização por evento sofrido por omissão.
     */
    public static final int DEFAULT_EVENT_PENALTY = 3;

    private int rescueCost = DEFAULT_RESCUE_COST;
    private int waterTimeBonus = DEFAULT_WATER_TIME_BONUS;
    private int ropeDiscountPercent = DEFAULT_ROPE_DISCOUNT_PERCENT;
    private int medkitExtraTurns = DEFAULT_MEDKIT_EXTRA_TURNS;
    private int unusedResourceValue = DEFAULT_UNUSED_RESOURCE_VALUE;
    private int eventPenalty = DEFAULT_EVENT_PENALTY;

    /**
     * @return custo em tempo de um resgate
     */
    public int getRescueCost() {
        return rescueCost;
    }

    /**
     * @param rescueCost custo de um resgate (não negativo)
     */
    public void setRescueCost(int rescueCost) {
        this.rescueCost = requireNonNegative(rescueCost);
    }

    /**
     * @return tempo devolvido pela água
     */
    public int getWaterTimeBonus() {
        return waterTimeBonus;
    }

    /**
     * @param waterTimeBonus tempo devolvido pela água (não negativo)
     */
    public void setWaterTimeBonus(int waterTimeBonus) {
        this.waterTimeBonus = requireNonNegative(waterTimeBonus);
    }

    /**
     * @return desconto da corda, em percentagem
     */
    public int getRopeDiscountPercent() {
        return ropeDiscountPercent;
    }

    /**
     * @param ropeDiscountPercent desconto entre 0 e 100
     */
    public void setRopeDiscountPercent(int ropeDiscountPercent) {
        if (ropeDiscountPercent < 0 || ropeDiscountPercent > 100) {
            throw new IllegalArgumentException("O desconto da corda tem de estar entre 0 e 100");
        }
        this.ropeDiscountPercent = ropeDiscountPercent;
    }

    /**
     * @return turnos acrescentados pelo kit médico
     */
    public int getMedkitExtraTurns() {
        return medkitExtraTurns;
    }

    /**
     * @param medkitExtraTurns turnos acrescentados (não negativo)
     */
    public void setMedkitExtraTurns(int medkitExtraTurns) {
        this.medkitExtraTurns = requireNonNegative(medkitExtraTurns);
    }

    /**
     * @return pontos de cada recurso não usado no fim da partida
     */
    public int getUnusedResourceValue() {
        return unusedResourceValue;
    }

    /**
     * @param unusedResourceValue pontos por recurso não usado (não negativo)
     */
    public void setUnusedResourceValue(int unusedResourceValue) {
        this.unusedResourceValue = requireNonNegative(unusedResourceValue);
    }

    /**
     * @return pontos perdidos por cada evento sofrido
     */
    public int getEventPenalty() {
        return eventPenalty;
    }

    /**
     * @param eventPenalty penalização por evento sofrido (não negativa)
     */
    public void setEventPenalty(int eventPenalty) {
        this.eventPenalty = requireNonNegative(eventPenalty);
    }

    /**
     * Custo de um movimento depois de aplicar o desconto da corda (arredondado
     * para cima, para que um movimento nunca fique gratuito por
     * arredondamento).
     *
     * @param cost custo atual do caminho
     * @return custo com desconto
     */
    public int applyRopeDiscount(int cost) {
        return (cost * (100 - ropeDiscountPercent) + 99) / 100;
    }

    private static int requireNonNegative(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("O valor não pode ser negativo");
        }
        return value;
    }
}
