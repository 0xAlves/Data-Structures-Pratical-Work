package pt.ipp.estg.game;

import pt.ipp.estg.model.Survivor;

/**
 * Entrada da min-heap de urgência dos sobreviventes.
 *
 * <p>
 * A chave é o <b>prazo absoluto</b> ({@code deadline} = turnos já jogados +
 * turnos restantes). Como no fim de cada turno <i>todos</i> os sobreviventes
 * disponíveis perdem uma unidade de urgência, o prazo absoluto não muda — a
 * ordem relativa na heap mantém-se válida sem a reorganizar. Só o kit médico
 * altera o prazo: nesse caso insere-se uma entrada nova e a antiga fica
 * <i>desatualizada</i> (é descartada quando chegar ao topo — "remoção
 * preguiçosa").</p>
 */
public final class UrgencyEntry implements Comparable<UrgencyEntry> {

    private final Survivor survivor;
    private final int deadline;
    private final int order;

    /**
     * Cria a entrada.
     *
     * @param survivor o sobrevivente
     * @param deadline prazo absoluto (turnos jogados + turnos restantes)
     * @param order ordem de inserção (desempate estável)
     */
    public UrgencyEntry(Survivor survivor, int deadline, int order) {
        this.survivor = survivor;
        this.deadline = deadline;
        this.order = order;
    }

    /**
     * @return o sobrevivente
     */
    public Survivor getSurvivor() {
        return survivor;
    }

    /**
     * @return o prazo absoluto
     */
    public int getDeadline() {
        return deadline;
    }

    /**
     * Indica se a entrada ainda corresponde ao estado atual do sobrevivente.
     *
     * @param completedTurns turnos já jogados
     * @return true se o sobrevivente está disponível e o prazo não mudou
     */
    public boolean isValid(int completedTurns) {
        return survivor.isAvailable() && deadline == completedTurns + survivor.getTurnsRemaining();
    }

    /**
     * Menor prazo primeiro; em empate, maior valor primeiro; depois ordem de
     * inserção.
     *
     * @param other outra entrada
     * @return resultado da comparação
     */
    @Override
    public int compareTo(UrgencyEntry other) {
        if (deadline != other.deadline) {
            return Integer.compare(deadline, other.deadline);
        }
        if (survivor.getValue() != other.survivor.getValue()) {
            return Integer.compare(other.survivor.getValue(), survivor.getValue());
        }
        return Integer.compare(order, other.order);
    }
}
