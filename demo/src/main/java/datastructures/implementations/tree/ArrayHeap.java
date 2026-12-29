package datastructures.implementations.tree;

import datastructures.ADTs.HeapADT;
import datastructures.exceptions.EmptyCollectionException;

/**
 * Implementação em array de uma <b>min-heap</b>: o menor elemento (segundo
 * {@link Comparable#compareTo}) está sempre na raiz (posição 0).
 *
 * <p>
 * Baseada na versão das aulas. Correções feitas pelo grupo:</p>
 * <ul>
 * <li>{@link #removeMin()} limpa a última posição ocupada (antes ficava lá uma
 * cópia do elemento, que podia "reaparecer" em pesquisas).</li>
 * <li>{@code heapifyRemove} usa {@code count} como limite em vez de testar
 * posições {@code null}, o que evitava {@link ArrayIndexOutOfBoundsException}
 * quando o filho calculado ficava fora do array.</li>
 * <li>{@link #findMin()} devolve {@code null} se a heap estiver vazia, em vez
 * de devolver um elemento antigo.</li>
 * </ul>
 *
 * <p>
 * Complexidades: {@code addElement} e {@code removeMin} O(log n);
 * {@code findMin} O(1).</p>
 *
 * @param <T> tipo dos elementos (devem implementar {@link Comparable})
 */
public class ArrayHeap<T> extends ArrayBinaryTree<T> implements HeapADT<T> {

    /**
     * Cria uma heap vazia.
     */
    public ArrayHeap() {
        super();
    }

    /**
     * Adiciona o elemento à heap na posição adequada. Elementos iguais ficam à
     * direita (depois) dos já existentes.
     *
     * @param obj o elemento a adicionar
     */
    @Override
    public void addElement(T obj) {
        if (count == tree.length) {
            expandCapacity();
        }
        tree[count] = obj;
        count++;
        if (count > 1) {
            heapifyAdd();
        }
    }

    /**
     * Reorganiza a heap depois de uma inserção, subindo o último elemento até à
     * sua posição correta.
     */
    @SuppressWarnings("unchecked")
    private void heapifyAdd() {
        int next = count - 1;
        T temp = tree[next];

        while ((next != 0) && (((Comparable<T>) temp).compareTo(tree[(next - 1) / 2]) < 0)) {
            tree[next] = tree[(next - 1) / 2];
            next = (next - 1) / 2;
        }
        tree[next] = temp;
    }

    /**
     * Duplica a capacidade do array.
     */
    @SuppressWarnings("unchecked")
    private void expandCapacity() {
        T[] newTree = (T[]) new Object[tree.length * 2];
        System.arraycopy(tree, 0, newTree, 0, tree.length);
        tree = newTree;
    }

    /**
     * Remove e devolve o menor elemento da heap.
     *
     * @return o menor elemento
     * @throws EmptyCollectionException se a heap estiver vazia
     */
    @Override
    public T removeMin() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Empty Heap");
        }
        T minElement = tree[0];
        tree[0] = tree[count - 1];
        tree[count - 1] = null;
        count--;
        if (count > 1) {
            heapifyRemove();
        }
        return minElement;
    }

    /**
     * Reorganiza a heap depois de remover a raiz, descendo o elemento da raiz
     * até à sua posição correta.
     */
    @SuppressWarnings("unchecked")
    private void heapifyRemove() {
        int node = 0;
        T temp = tree[node];
        int next = smallerChild(node);

        while (next != -1 && ((Comparable<T>) tree[next]).compareTo(temp) < 0) {
            tree[node] = tree[next];
            node = next;
            next = smallerChild(node);
        }
        tree[node] = temp;
    }

    /**
     * Devolve o índice do menor filho do nó indicado, ou -1 se não tiver
     * filhos.
     *
     * @param node índice do nó
     * @return índice do menor filho ou -1
     */
    @SuppressWarnings("unchecked")
    private int smallerChild(int node) {
        int left = 2 * node + 1;
        int right = 2 * (node + 1);

        if (left >= count) {
            return -1;
        }
        if (right >= count) {
            return left;
        }
        return ((Comparable<T>) tree[left]).compareTo(tree[right]) <= 0 ? left : right;
    }

    /**
     * Devolve, sem remover, o menor elemento.
     *
     * @return o menor elemento, ou {@code null} se a heap estiver vazia
     */
    @Override
    public T findMin() {
        if (isEmpty()) {
            return null;
        }
        return tree[0];
    }

}
