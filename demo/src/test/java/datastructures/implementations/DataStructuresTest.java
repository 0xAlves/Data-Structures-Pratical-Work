package datastructures.implementations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import datastructures.exceptions.EmptyCollectionException;
import datastructures.implementations.graph.Network;
import datastructures.implementations.lists.ArrayUnorderedList;
import datastructures.implementations.queue.LinkedQueue;
import datastructures.implementations.stack.LinkedStack;
import datastructures.implementations.tree.ArrayHeap;
import java.util.Iterator;
import org.junit.jupiter.api.Test;

/**
 * Testes das estruturas de dados do grupo.
 */
class DataStructuresTest {

    @Test
    void stackIsLifoAndPopKeepsRemainingElements() throws EmptyCollectionException {
        LinkedStack<String> stack = new LinkedStack<>();
        stack.push("a");
        stack.push("b");
        stack.push("c");
        assertEquals("c", stack.pop());
        // na versão das aulas, depois de um pop a pilha ficava vazia (bug corrigido)
        assertEquals(2, stack.size());
        assertEquals("b", stack.peek());
        assertEquals("b", stack.pop());
        assertEquals("a", stack.pop());
        assertTrue(stack.isEmpty());
        assertThrows(EmptyCollectionException.class, stack::pop);
    }

    @Test
    void stackIteratorGoesFromTopToBottom() {
        LinkedStack<Integer> stack = new LinkedStack<>();
        for (int i = 1; i <= 3; i++) {
            stack.push(i);
        }
        StringBuilder sb = new StringBuilder();
        for (int x : stack) {
            sb.append(x);
        }
        assertEquals("321", sb.toString());
        assertEquals(3, stack.size());
    }

    @Test
    void queueIsFifo() throws EmptyCollectionException {
        LinkedQueue<Integer> queue = new LinkedQueue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        assertEquals(1, queue.first());
        assertEquals(1, queue.dequeue());
        assertEquals(2, queue.dequeue());
        assertEquals(3, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    void heapReturnsElementsInAscendingOrder() throws EmptyCollectionException {
        ArrayHeap<Integer> heap = new ArrayHeap<>();
        int[] values = {7, 3, 9, 1, 8, 2, 6, 5, 4, 0, 12, 11, 10, 15, 14, 13};
        for (int v : values) {
            heap.addElement(v);
        }
        for (int expected = 0; expected < values.length; expected++) {
            assertEquals(expected, heap.findMin());
            assertEquals(expected, heap.removeMin());
        }
        assertTrue(heap.isEmpty());
        assertNull(heap.findMin());
        assertThrows(EmptyCollectionException.class, heap::removeMin);
    }

    @Test
    void heapDoesNotKeepRemovedElements() throws EmptyCollectionException {
        ArrayHeap<Integer> heap = new ArrayHeap<>();
        heap.addElement(5);
        heap.addElement(1);
        heap.removeMin();
        heap.removeMin();
        assertFalse(heap.contains(5));
        assertFalse(heap.contains(1));
    }

    @Test
    void listIteratorDetectsConcurrentModificationAfterAdd() {
        ArrayUnorderedList<Integer> list = new ArrayUnorderedList<>();
        list.addToRear(1);
        Iterator<Integer> it = list.iterator();
        list.addToRear(2);
        assertThrows(java.util.ConcurrentModificationException.class, it::hasNext);
    }

    private Network<String> sampleNetwork() {
        Network<String> n = new Network<>(2);
        for (String v : new String[]{"A", "B", "C", "D", "E"}) {
            n.addVertex(v);
        }
        n.addEdge("A", "B", 4);
        n.addEdge("A", "C", 1);
        n.addEdge("C", "B", 2);
        n.addEdge("B", "D", 5);
        n.addEdge("C", "D", 9);
        return n;
    }

    private static String join(Iterator<String> it) {
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }

    @Test
    void dijkstraFindsLowestCostPath() {
        Network<String> n = sampleNetwork();
        assertEquals("ACBD", join(n.iteratorShortestPath("A", "D")));
        assertEquals(8.0, n.shortestPathWeight("A", "D"));
        assertEquals(Double.POSITIVE_INFINITY, n.shortestPathWeight("A", "E"));
        assertEquals("", join(n.iteratorShortestPath("A", "E")));
    }

    @Test
    void dijkstraReactsToWeightChangesAndRemovedEdges() {
        Network<String> n = sampleNetwork();
        n.setEdgeWeight("C", "B", 10);
        assertEquals("ABD", join(n.iteratorShortestPath("A", "D")));
        n.removeEdge("A", "B");
        assertEquals("ACD", join(n.iteratorShortestPath("A", "D")));
        n.addEdge("A", "E", 1);
        n.addEdge("E", "D", 1);
        assertEquals("AED", join(n.iteratorShortestPath("A", "D")));
    }

    @Test
    void dijkstraRespectsVertexFilter() {
        Network<String> n = sampleNetwork();
        assertEquals("ABD", join(n.iteratorShortestPath("A", "D", v -> !v.equals("C"))));
        assertEquals(9.0, n.shortestPathWeight("A", "D", v -> !v.equals("C")));
    }

    @Test
    void removeVertexKeepsOtherEdges() {
        Network<String> n = sampleNetwork();
        n.removeVertex("C");
        assertEquals(4, n.size());
        assertEquals(4.0, n.getEdgeWeight("A", "B"));
        assertEquals(5.0, n.getEdgeWeight("B", "D"));
        assertFalse(n.hasEdge("A", "D"));
        assertEquals("ABD", join(n.iteratorShortestPath("A", "D")));
    }

    @Test
    void traversalsVisitReachableVertices() {
        Network<String> n = sampleNetwork();
        assertEquals("ABCD", join(n.iteratorBFS("A")));
        assertEquals(4, join(n.iteratorDFS("A")).length());
        assertFalse(n.isConnected());
        n.addEdge("D", "E");
        assertTrue(n.isConnected());
    }
}
