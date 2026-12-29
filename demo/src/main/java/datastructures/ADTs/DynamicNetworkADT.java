package datastructures.ADTs;

import java.util.Iterator;

/**
 * Extensão (feita pelo grupo) da {@link NetworkADT} dada nas aulas, para redes
 * cujos pesos e arestas mudam durante a execução.
 *
 * <p>
 * O enunciado permite <b>estender</b> as interfaces das aulas, mas não
 * alterá-las: por isso {@link GraphADT} e {@link NetworkADT} ficam exatamente
 * como foram dadas, e as operações adicionais necessárias ao jogo ficam nesta
 * subinterface.</p>
 *
 * @param <T> tipo dos vértices
 */
public interface DynamicNetworkADT<T> extends NetworkADT<T> {

    /**
     * Indica se o vértice pertence à rede.
     *
     * @param vertex o vértice
     * @return true se existir
     */
    boolean containsVertex(T vertex);

    /**
     * Indica se existe uma aresta entre os dois vértices.
     *
     * @param vertex1 primeiro vértice
     * @param vertex2 segundo vértice
     * @return true se existir aresta
     */
    boolean hasEdge(T vertex1, T vertex2);

    /**
     * Devolve o peso da aresta entre os dois vértices.
     *
     * @param vertex1 primeiro vértice
     * @param vertex2 segundo vértice
     * @return o peso, ou {@link Double#POSITIVE_INFINITY} se não houver aresta
     */
    double getEdgeWeight(T vertex1, T vertex2);

    /**
     * Altera o peso de uma aresta existente.
     *
     * @param vertex1 primeiro vértice
     * @param vertex2 segundo vértice
     * @param weight novo peso (não negativo)
     * @throws IllegalArgumentException se a aresta não existir ou o peso for
     * negativo
     */
    void setEdgeWeight(T vertex1, T vertex2, double weight);

    /**
     * Devolve um iterador sobre os vértices adjacentes ao vértice indicado.
     *
     * @param vertex o vértice
     * @return iterador sobre os vizinhos
     */
    Iterator<T> iteratorAdjacent(T vertex);

    /**
     * Devolve um iterador sobre todos os vértices da rede.
     *
     * @return iterador sobre os vértices
     */
    Iterator<T> iteratorVertices();

    /**
     * Caminho de menor custo (Dijkstra) usando apenas os vértices aceites pelo
     * filtro.
     *
     * @param startVertex vértice de partida
     * @param targetVertex vértice de destino
     * @param filter filtro de vértices admissíveis ({@code null} = todos)
     * @return iterador com o caminho (vazio se não houver caminho)
     */
    Iterator<T> iteratorShortestPath(T startVertex, T targetVertex, VertexFilter<T> filter);

    /**
     * Custo do caminho de menor custo usando apenas os vértices aceites pelo
     * filtro.
     *
     * @param startVertex vértice de partida
     * @param targetVertex vértice de destino
     * @param filter filtro de vértices admissíveis ({@code null} = todos)
     * @return o custo, ou {@link Double#POSITIVE_INFINITY} se não houver
     * caminho
     */
    double shortestPathWeight(T startVertex, T targetVertex, VertexFilter<T> filter);

    /**
     * Filtro de vértices usado para restringir a pesquisa de caminhos (por
     * exemplo, apenas aos locais que o jogador conhece).
     *
     * @param <T> tipo dos vértices
     */
    @FunctionalInterface
    interface VertexFilter<T> {

        /**
         * Indica se o vértice pode fazer parte do caminho.
         *
         * @param vertex o vértice
         * @return true se for admissível
         */
        boolean accept(T vertex);
    }
}
