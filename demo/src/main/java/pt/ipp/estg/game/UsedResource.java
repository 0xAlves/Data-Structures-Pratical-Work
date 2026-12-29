package pt.ipp.estg.game;

import pt.ipp.estg.model.Resource;

/**
 * Registo da utilização de um recurso (para o relatório final).
 */
public final class UsedResource {

    private final Resource resource;
    private final int turn;
    private final String effect;

    /**
     * Cria o registo.
     *
     * @param resource o recurso usado
     * @param turn turno em que foi usado
     * @param effect descrição do efeito
     */
    public UsedResource(Resource resource, int turn, String effect) {
        this.resource = resource;
        this.turn = turn;
        this.effect = effect;
    }

    /**
     * @return o recurso
     */
    public Resource getResource() {
        return resource;
    }

    /**
     * @return o turno
     */
    public int getTurn() {
        return turn;
    }

    /**
     * @return o efeito
     */
    public String getEffect() {
        return effect;
    }
}
