package pt.ipp.estg.io;

import datastructures.implementations.lists.ArrayUnorderedList;

/**
 * Mapa inválido: contém a lista de todos os problemas encontrados, para que o
 * utilizador os possa corrigir de uma só vez.
 */
public class MapValidationException extends Exception {

    private final ArrayUnorderedList<String> errors;

    /**
     * Cria a exceção com uma lista de erros.
     *
     * @param errors os erros encontrados (pelo menos um)
     */
    public MapValidationException(ArrayUnorderedList<String> errors) {
        super(buildMessage(errors));
        this.errors = errors;
    }

    /**
     * Cria a exceção com um único erro.
     *
     * @param error o erro
     */
    public MapValidationException(String error) {
        this(single(error));
    }

    private static ArrayUnorderedList<String> single(String error) {
        ArrayUnorderedList<String> list = new ArrayUnorderedList<>();
        list.addToRear(error);
        return list;
    }

    private static String buildMessage(ArrayUnorderedList<String> errors) {
        StringBuilder sb = new StringBuilder("Mapa inválido (" + errors.size() + " erro(s)):");
        for (String e : errors) {
            sb.append("\n  - ").append(e);
        }
        return sb.toString();
    }

    /**
     * @return a lista de erros
     */
    public ArrayUnorderedList<String> getErrors() {
        return errors;
    }
}
