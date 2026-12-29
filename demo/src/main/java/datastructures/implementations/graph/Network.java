package datastructures.implementations.graph;

import datastructures.ADTs.DynamicNetworkADT;
import datastructures.exceptions.EmptyCollectionException;
import datastructures.implementations.lists.ArrayUnorderedList;
import datastructures.implementations.queue.LinkedQueue;
import datastructures.implementations.stack.LinkedStack;
import datastructures.implementations.tree.ArrayHeap;
import java.util.Iterator;

/**
 * Rede (grafo pesado, não dirigido) implementada com <b>matriz de
 * adjacência</b> de pesos.
 *
 * <p>
 * Segue a estrutura da {@code GraphAdjMatrix} das aulas, mas cada célula guarda
 * o <i>peso</i> da aresta (em vez de 0/1). A ausência de aresta é representada
 * por {@link Double#POSITIVE_INFINITY}.</p>
 *
 * <p>
 * Porquê matriz de adjacência? Os mapas do jogo têm poucas dezenas de locais e
 * as operações mais frequentes durante a partida são <i>consultar/alterar o
 * peso de uma aresta</i> (eventos de perigo: bloquear, aumentar custo, criar
 * caminho) — que numa matriz são O(1).</p>
 *
 * <p>
 * O caminho de menor custo é calculado com o algoritmo de <b>Dijkstra</b>,
 * usando a {@link ArrayHeap} (min-heap) como fila de prioridade.</p>
 *
 * @param <T> tipo dos vértices (devem implementar {@code equals})
 */
public class Network<T> implements DynamicNetworkADT<T> {

    /**
     * Capacidade inicial.
     */
    private static final int DEFAULT_CAPACITY = 10;

    /**
     * Fator de expansão da capacidade.
     */
    private static final int EXPANSION_FACTOR = 2;

    /**
     * Valor que representa "sem aresta".
     */
    private static final double NO_EDGE = Double.POSITIVE_INFINITY;

    /**
     * Peso usado por {@link #addEdge(Object, Object)} (aresta sem peso).
     */
    private static final double DEFAULT_WEIGHT = 1.0;

    /**
     * Vértices da rede.
     */
    protected T[] vertices;

    /**
     * Matriz de pesos: {@code adjMatrix[i][j]} é o peso da aresta i–j.
     */
    protected double[][] adjMatrix;

    /**
     * Número de vértices.
     */
    protected int numVertices;

    /**
     * Cria uma rede vazia.
     */
    public Network() {
        this(DEFAULT_CAPACITY);
    }

    /**
     * Cria uma rede vazia com a capacidade indicada.
     *
     * @param initialCapacity capacidade inicial (maior que zero)
     */
    @SuppressWarnings("unchecked")
    public Network(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero");
        }
        this.vertices = (T[]) new Object[initialCapacity];
        this.adjMatrix = new double[initialCapacity][initialCapacity];
        this.numVertices = 0;
    }

    // ------------------------------------------------------------------
    // Vértices
    // ------------------------------------------------------------------
    /**
     * Adiciona um vértice (sem arestas).
     *
     * @param vertex o vértice a adicionar
     */
    @Override
    public void addVertex(T vertex) {
        if (vertex == null) {
            throw new IllegalArgumentException("The Element Cant Be Null");
        }
        if (getIndex(vertex) != -1) {
            throw new IllegalArgumentException("Vertex already exists: " + vertex);
        }
        if (this.numVertices == this.vertices.length) {
            expandCapacity();
        }

        vertices[numVertices] = vertex;
        for (int i = 0; i <= numVertices; i++) {
            adjMatrix[numVertices][i] = NO_EDGE;
            adjMatrix[i][numVertices] = NO_EDGE;
        }
        numVertices++;
    }

    /**
     * Duplica a capacidade dos arrays.
     */
    @SuppressWarnings("unchecked")
    private void expandCapacity() {
        int newCapacity = vertices.length * EXPANSION_FACTOR;
        T[] newVertices = (T[]) new Object[newCapacity];
        System.arraycopy(vertices, 0, newVertices, 0, numVertices);
        this.vertices = newVertices;

        double[][] newMatrix = new double[newCapacity][newCapacity];
        for (int i = 0; i < numVertices; i++) {
            System.arraycopy(adjMatrix[i], 0, newMatrix[i], 0, numVertices);
        }
        this.adjMatrix = newMatrix;
    }

    /**
     * Remove o vértice e todas as suas arestas.
     *
     * @param vertex o vértice a remover
     */
    @Override
    public void removeVertex(T vertex) {
        int index = getIndex(vertex);
        if (index != -1) {
            removeVertex(index);
        }
    }

    /**
     * Remove o vértice no índice indicado, deslocando linhas e colunas da
     * matriz.
     *
     * @param index índice do vértice
     */
    private void removeVertex(int index) {
        for (int i = index; i < numVertices - 1; i++) {
            vertices[i] = vertices[i + 1];
        }
        vertices[numVertices - 1] = null;

        // remove a linha "index"
        for (int i = index; i < numVertices - 1; i++) {
            for (int j = 0; j < numVertices; j++) {
                adjMatrix[i][j] = adjMatrix[i + 1][j];
            }
        }
        // remove a coluna "index"
        for (int j = index; j < numVertices - 1; j++) {
            for (int i = 0; i < numVertices - 1; i++) {
                adjMatrix[i][j] = adjMatrix[i][j + 1];
            }
        }
        numVertices--;
        for (int i = 0; i <= numVertices; i++) {
            adjMatrix[numVertices][i] = NO_EDGE;
            adjMatrix[i][numVertices] = NO_EDGE;
        }
    }

    /**
     * Devolve o índice do vértice, ou -1 se não existir. O(n).
     *
     * @param vertex o vértice
     * @return índice ou -1
     */
    protected int getIndex(T vertex) {
        if (vertex == null) {
            return -1;
        }
        for (int i = 0; i < numVertices; i++) {
            if (vertices[i].equals(vertex)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Indica se o índice corresponde a um vértice.
     *
     * @param index o índice
     * @return true se for válido
     */
    private boolean indexIsValid(int index) {
        return index >= 0 && index < numVertices;
    }

    /**
     * Devolve o índice do vértice ou lança exceção se não existir.
     *
     * @param vertex o vértice
     * @return o índice
     */
    private int requireIndex(T vertex) {
        int index = getIndex(vertex);
        if (index == -1) {
            throw new IllegalArgumentException("Vertex not found: " + vertex);
        }
        return index;
    }

    @Override
    public boolean containsVertex(T vertex) {
        return getIndex(vertex) != -1;
    }

    // ------------------------------------------------------------------
    // Arestas
    // ------------------------------------------------------------------
    /**
     * Adiciona uma aresta com o peso por omissão (1).
     *
     * @param vertex1 primeiro vértice
     * @param vertex2 segundo vértice
     */
    @Override
    public void addEdge(T vertex1, T vertex2) {
        addEdge(vertex1, vertex2, DEFAULT_WEIGHT);
    }

    /**
     * Adiciona (ou substitui) uma aresta bidirecional com o peso indicado.
     *
     * @param vertex1 primeiro vértice
     * @param vertex2 segundo vértice
     * @param weight peso (não negativo)
     */
    @Override
    public void addEdge(T vertex1, T vertex2, double weight) {
        if (weight < 0 || Double.isNaN(weight) || Double.isInfinite(weight)) {
            throw new IllegalArgumentException("Invalid weight: " + weight);
        }
        int i = requireIndex(vertex1);
        int j = requireIndex(vertex2);
        if (i == j) {
            throw new IllegalArgumentException("Self loops are not allowed");
        }
        adjMatrix[i][j] = weight;
        adjMatrix[j][i] = weight;
    }

    /**
     * Remove a aresta entre os dois vértices (se existir).
     *
     * @param vertex1 primeiro vértice
     * @param vertex2 segundo vértice
     */
    @Override
    public void removeEdge(T vertex1, T vertex2) {
        int i = getIndex(vertex1);
        int j = getIndex(vertex2);
        if (indexIsValid(i) && indexIsValid(j)) {
            adjMatrix[i][j] = NO_EDGE;
            adjMatrix[j][i] = NO_EDGE;
        }
    }

    @Override
    public boolean hasEdge(T vertex1, T vertex2) {
        return getEdgeWeight(vertex1, vertex2) != NO_EDGE;
    }

    @Override
    public double getEdgeWeight(T vertex1, T vertex2) {
        int i = getIndex(vertex1);
        int j = getIndex(vertex2);
        if (!indexIsValid(i) || !indexIsValid(j)) {
            return NO_EDGE;
        }
        return adjMatrix[i][j];
    }

    @Override
    public void setEdgeWeight(T vertex1, T vertex2, double weight) {
        if (!hasEdge(vertex1, vertex2)) {
            throw new IllegalArgumentException("Edge does not exist");
        }
        addEdge(vertex1, vertex2, weight);
    }

    @Override
    public Iterator<T> iteratorAdjacent(T vertex) {
        ArrayUnorderedList<T> result = new ArrayUnorderedList<>();
        int index = getIndex(vertex);
        if (indexIsValid(index)) {
            for (int i = 0; i < numVertices; i++) {
                if (adjMatrix[index][i] != NO_EDGE) {
                    result.addToRear(vertices[i]);
                }
            }
        }
        return result.iterator();
    }

    @Override
    public Iterator<T> iteratorVertices() {
        ArrayUnorderedList<T> result = new ArrayUnorderedList<>();
        for (int i = 0; i < numVertices; i++) {
            result.addToRear(vertices[i]);
        }
        return result.iterator();
    }

    // ------------------------------------------------------------------
    // Travessias
    // ------------------------------------------------------------------
    /**
     * Travessia em largura (BFS) a partir do vértice indicado, usando uma
     * fila.
     *
     * @param startVertex vértice inicial
     * @return iterador pela ordem de visita
     */
    @Override
    public Iterator<T> iteratorBFS(T startVertex) {
        ArrayUnorderedList<T> resultList = new ArrayUnorderedList<>();
        int startIndex = getIndex(startVertex);
        if (!indexIsValid(startIndex)) {
            return resultList.iterator();
        }

        LinkedQueue<Integer> traversalQueue = new LinkedQueue<>();
        boolean[] visited = new boolean[numVertices];
        traversalQueue.enqueue(startIndex);
        visited[startIndex] = true;

        try {
            while (!traversalQueue.isEmpty()) {
                int x = traversalQueue.dequeue();
                resultList.addToRear(vertices[x]);
                for (int i = 0; i < numVertices; i++) {
                    if (adjMatrix[x][i] != NO_EDGE && !visited[i]) {
                        traversalQueue.enqueue(i);
                        visited[i] = true;
                    }
                }
            }
        } catch (EmptyCollectionException ex) {
            // impossível: só se faz dequeue depois de verificar isEmpty()
        }
        return resultList.iterator();
    }

    /**
     * Travessia em profundidade (DFS) a partir do vértice indicado, usando uma
     * pilha.
     *
     * @param startVertex vértice inicial
     * @return iterador pela ordem de visita
     */
    @Override
    public Iterator<T> iteratorDFS(T startVertex) {
        ArrayUnorderedList<T> resultList = new ArrayUnorderedList<>();
        int startIndex = getIndex(startVertex);
        if (!indexIsValid(startIndex)) {
            return resultList.iterator();
        }

        LinkedStack<Integer> traversalStack = new LinkedStack<>();
        boolean[] visited = new boolean[numVertices];
        traversalStack.push(startIndex);
        resultList.addToRear(vertices[startIndex]);
        visited[startIndex] = true;

        try {
            while (!traversalStack.isEmpty()) {
                int x = traversalStack.peek();
                boolean found = false;
                for (int i = 0; i < numVertices && !found; i++) {
                    if (adjMatrix[x][i] != NO_EDGE && !visited[i]) {
                        traversalStack.push(i);
                        resultList.addToRear(vertices[i]);
                        visited[i] = true;
                        found = true;
                    }
                }
                if (!found) {
                    traversalStack.pop();
                }
            }
        } catch (EmptyCollectionException ex) {
            // impossível: só se faz peek/pop depois de verificar isEmpty()
        }
        return resultList.iterator();
    }

    // ------------------------------------------------------------------
    // Caminho de menor custo (Dijkstra)
    // ------------------------------------------------------------------
    /**
     * Entrada da fila de prioridade do Dijkstra: vértice + distância provisória.
     */
    private static final class DistanceEntry implements Comparable<DistanceEntry> {

        private final int index;
        private final double distance;

        DistanceEntry(int index, double distance) {
            this.index = index;
            this.distance = distance;
        }

        @Override
        public int compareTo(DistanceEntry other) {
            int result = Double.compare(this.distance, other.distance);
            return result != 0 ? result : Integer.compare(this.index, other.index);
        }
    }

    /**
     * Algoritmo de Dijkstra a partir de {@code start}. Preenche {@code dist} e
     * {@code previous}. Usa uma min-heap com "remoção preguiçosa": quando a
     * distância de um vértice melhora, insere-se uma nova entrada e as antigas
     * são ignoradas ao sair da heap.
     *
     * <p>
     * Complexidade: O(V² ) com matriz de adjacência (cada vértice percorre a
     * sua linha) + O(E log V) das operações sobre a heap.</p>
     *
     * @param start índice de partida
     * @param filter vértices admissíveis ({@code null} = todos)
     * @param dist distâncias calculadas (saída)
     * @param previous antecessor de cada vértice no caminho (saída)
     */
    private void dijkstra(int start, VertexFilter<T> filter, double[] dist, int[] previous) {
        boolean[] done = new boolean[numVertices];
        for (int i = 0; i < numVertices; i++) {
            dist[i] = NO_EDGE;
            previous[i] = -1;
        }
        dist[start] = 0;

        ArrayHeap<DistanceEntry> heap = new ArrayHeap<>();
        heap.addElement(new DistanceEntry(start, 0));

        try {
            while (!heap.isEmpty()) {
                DistanceEntry entry = heap.removeMin();
                int u = entry.index;
                if (done[u]) {
                    continue; // entrada desatualizada
                }
                done[u] = true;

                for (int v = 0; v < numVertices; v++) {
                    double w = adjMatrix[u][v];
                    if (w == NO_EDGE || done[v]) {
                        continue;
                    }
                    if (filter != null && !filter.accept(vertices[v])) {
                        continue;
                    }
                    double candidate = dist[u] + w;
                    if (candidate < dist[v]) {
                        dist[v] = candidate;
                        previous[v] = u;
                        heap.addElement(new DistanceEntry(v, candidate));
                    }
                }
            }
        } catch (EmptyCollectionException ex) {
            // impossível: só se remove depois de verificar isEmpty()
        }
    }

    @Override
    public Iterator<T> iteratorShortestPath(T startVertex, T targetVertex) {
        return iteratorShortestPath(startVertex, targetVertex, null);
    }

    @Override
    public Iterator<T> iteratorShortestPath(T startVertex, T targetVertex, VertexFilter<T> filter) {
        ArrayUnorderedList<T> result = new ArrayUnorderedList<>();
        int start = getIndex(startVertex);
        int target = getIndex(targetVertex);
        if (!indexIsValid(start) || !indexIsValid(target)) {
            return result.iterator();
        }
        if (filter != null && !filter.accept(targetVertex)) {
            return result.iterator();
        }

        double[] dist = new double[numVertices];
        int[] previous = new int[numVertices];
        dijkstra(start, filter, dist, previous);

        if (dist[target] == NO_EDGE) {
            return result.iterator();
        }
        int current = target;
        while (current != -1) {
            result.addToFront(vertices[current]);
            current = previous[current];
        }
        return result.iterator();
    }

    @Override
    public double shortestPathWeight(T vertex1, T vertex2) {
        return shortestPathWeight(vertex1, vertex2, null);
    }

    @Override
    public double shortestPathWeight(T startVertex, T targetVertex, VertexFilter<T> filter) {
        int start = getIndex(startVertex);
        int target = getIndex(targetVertex);
        if (!indexIsValid(start) || !indexIsValid(target)) {
            return NO_EDGE;
        }
        if (filter != null && !filter.accept(targetVertex)) {
            return NO_EDGE;
        }
        double[] dist = new double[numVertices];
        int[] previous = new int[numVertices];
        dijkstra(start, filter, dist, previous);
        return dist[target];
    }

    // ------------------------------------------------------------------
    // Outros
    // ------------------------------------------------------------------
    @Override
    public boolean isEmpty() {
        return numVertices == 0;
    }

    @Override
    public boolean isConnected() {
        if (isEmpty()) {
            return false;
        }
        Iterator<T> it = iteratorBFS(vertices[0]);
        int counter = 0;
        while (it.hasNext()) {
            it.next();
            counter++;
        }
        return counter == numVertices;
    }

    @Override
    public int size() {
        return numVertices;
    }

    @Override
    public String toString() {
        if (numVertices == 0) {
            return "Network is empty";
        }
        StringBuilder sb = new StringBuilder("Adjacency Matrix (weights)\n");
        for (int i = 0; i < numVertices; i++) {
            sb.append(i).append('\t').append(vertices[i]).append('\t');
            for (int j = 0; j < numVertices; j++) {
                sb.append(adjMatrix[i][j] == NO_EDGE ? "-" : String.valueOf(adjMatrix[i][j])).append(' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
