package datastructures.implementations.stack;

import datastructures.ADTs.StackADT;
import datastructures.exceptions.EmptyCollectionException;
import datastructures.implementations.nodes.LinearNode;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Implementação ligada de uma pilha (LIFO - Last In, First Out).
 *
 * <p>
 * Baseada na versão das aulas, com duas alterações feitas pelo grupo:</p>
 * <ul>
 * <li><b>Correção</b> do método {@link #pop()}: a versão original cortava a
 * ligação {@code next} do topo <i>antes</i> de avançar a cabeça, o que deixava
 * a pilha vazia após qualquer {@code pop}.</li>
 * <li><b>Extensão</b>: a classe passa a ser {@link Iterable}, percorrendo os
 * elementos do topo para a base, sem os remover (necessário para mostrar os
 * recursos do jogador pela ordem em que podem ser usados).</li>
 * </ul>
 * A interface {@link StackADT} não foi alterada.
 *
 * @param <T> tipo dos elementos guardados
 * @author Carlos Barbosa (versão original), grupo de trabalho (correções)
 */
public class LinkedStack<T> implements StackADT<T>, Iterable<T> {

    /**
     * Número de elementos da pilha.
     */
    private int size;

    /**
     * Nó do topo da pilha.
     */
    private LinearNode<T> head;

    /**
     * Cria uma pilha vazia.
     */
    public LinkedStack() {
        this.size = 0;
        this.head = null;
    }

    /**
     * Cria uma pilha com um elemento.
     *
     * @param element o elemento inicial
     */
    public LinkedStack(T element) {
        this.head = new LinearNode<>(element);
        this.size = 1;
    }

    /**
     * Coloca o elemento no topo da pilha. Complexidade O(1).
     *
     * @param element elemento a colocar
     */
    @Override
    public void push(T element) {
        LinearNode<T> newElement = new LinearNode<>(element);

        newElement.setNext(this.head);
        this.head = newElement;
        this.size++;
    }

    /**
     * Remove e devolve o elemento do topo. Complexidade O(1).
     *
     * @return o elemento do topo
     * @throws EmptyCollectionException se a pilha estiver vazia
     */
    @Override
    public T pop() throws EmptyCollectionException {
        if (this.isEmpty()) {
            throw new EmptyCollectionException("The Stack Is Empty");
        }

        LinearNode<T> oldHead = this.head;
        this.head = oldHead.getNext();
        oldHead.setNext(null);
        this.size--;

        return oldHead.getElement();
    }

    /**
     * Devolve, sem remover, o elemento do topo. Complexidade O(1).
     *
     * @return o elemento do topo
     * @throws EmptyCollectionException se a pilha estiver vazia
     */
    @Override
    public T peek() throws EmptyCollectionException {
        if (this.isEmpty()) {
            throw new EmptyCollectionException("The Stack Is Empty");
        }

        return this.head.getElement();
    }

    /**
     * Indica se a pilha está vazia.
     *
     * @return true se não tiver elementos
     */
    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }

    /**
     * Devolve o número de elementos.
     *
     * @return o tamanho da pilha
     */
    @Override
    public int size() {
        return this.size;
    }

    /**
     * Devolve um iterador que percorre a pilha do topo para a base, sem
     * remover elementos.
     *
     * @return iterador topo → base
     */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private LinearNode<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (current == null) {
                    throw new NoSuchElementException("No more elements");
                }
                T element = current.getElement();
                current = current.getNext();
                return element;
            }
        };
    }

    /**
     * Representação textual da pilha, do topo para a base.
     *
     * @return texto com um elemento por linha
     */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        LinearNode<T> current = this.head;

        while (current != null) {
            s.append(current.getElement()).append('\n');
            current = current.getNext();
        }

        return s.toString();
    }

}
