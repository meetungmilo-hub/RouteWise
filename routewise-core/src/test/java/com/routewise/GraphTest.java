
package com.routewise.graph;

import com.routewise.model.Node;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GraphTest {

    private final Graph graph = new Graph();

    private final Node a = new Node("A");
    private final Node b = new Node("B");

    @Test
    void shouldAddNode() {
        graph.addNode(a);

        assertTrue(graph.containsNode(a));
        assertEquals(1, graph.nodeCount());
    }

    @Test
    void shouldNotDuplicateNode() {
        graph.addNode(a);
        graph.addNode(new Node("A"));

        assertEquals(1, graph.nodeCount());
    }

    @Test
    void shouldAddDirectedEdge() {
        graph.addEdge(a, b, 5);

        assertEquals(2, graph.nodeCount());
        assertEquals(1, graph.edgeCount());

        assertEquals(1, graph.getNeighbors(a).size());
        assertTrue(graph.getNeighbors(b).isEmpty());

        assertEquals(
            5.0,
            graph.getNeighbors(a).get(0).distanceKm(),
            1e-9
        );
    }

    @Test
    void shouldAddBidirectionalEdge() {
        graph.addBidirectionalEdge(a, b, 5);

        assertEquals(2, graph.edgeCount());
        assertEquals(1, graph.getNeighbors(a).size());
        assertEquals(1, graph.getNeighbors(b).size());
    }

    @Test
    void shouldRejectNegativeDistance() {
        assertThrows(
            IllegalArgumentException.class,
            () -> graph.addEdge(a, b, -5)
        );
    }

    @Test
    void shouldProtectAdjacencyList() {
        graph.addEdge(a, b, 5);

        assertThrows(
            UnsupportedOperationException.class,
            () -> graph.getNeighbors(a).clear()
        );
    }

    @Test
    void shouldHandleIsolatedNode() {
        graph.addNode(a);

        assertTrue(graph.getNeighbors(a).isEmpty());
        assertEquals(0, graph.edgeCount());
    }
}
