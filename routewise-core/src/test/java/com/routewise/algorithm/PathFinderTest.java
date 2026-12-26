
package com.routewise.algorithm;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import com.routewise.graph.Graph;
import com.routewise.model.Node;
import com.routewise.model.Route;

class PathFinderTest {

    static Stream<PathFinder> algorithms() {
        return Stream.of(
            new BFS(),
            new Dijkstra(),
            new AStar((a, b) -> 0.0)
        );
    }

    @ParameterizedTest
    @MethodSource("algorithms")
    void shouldFindDirectRoute(PathFinder finder) {

        Node a = new Node("A");
        Node b = new Node("B");

        Graph graph = new Graph();
        graph.addEdge(a, b, 5);

        Route result = finder.findPath(graph, a, b);

        assertEquals(List.of(a, b), result.path());
        assertEquals(5.0, result.totalDistanceKm(), 1e-9);
        assertTrue(result.isReachable());
    }

    @ParameterizedTest
    @MethodSource("algorithms")
    void shouldHandleUnreachableNode(PathFinder finder) {

        Node a = new Node("A");
        Node b = new Node("B");

        Graph graph = new Graph();
        graph.addNode(a);
        graph.addNode(b);

        Route result = finder.findPath(graph, a, b);

        assertFalse(result.isReachable());
        assertTrue(result.path().isEmpty());

        assertEquals(
            Double.POSITIVE_INFINITY,
            result.totalDistanceKm()
        );
    }

    @ParameterizedTest
    @MethodSource("algorithms")
    void shouldHandleSameNode(PathFinder finder) {

        Node a = new Node("A");

        Graph graph = new Graph();
        graph.addNode(a);

        Route result = finder.findPath(graph, a, a);

        assertEquals(List.of(a), result.path());
        assertEquals(0.0, result.totalDistanceKm());
    }

    @ParameterizedTest
    @MethodSource("algorithms")
    void shouldRespectOneWayRoad(PathFinder finder) {

        Node a = new Node("A");
        Node b = new Node("B");

        Graph graph = new Graph();
        graph.addEdge(a, b, 5);

        assertFalse(
            finder.findPath(graph, b, a).isReachable()
        );
    }

    @Test
    void shouldCompareWeightedRoutes() {

        Node a = new Node("A");
        Node b = new Node("B");
        Node c = new Node("C");

        Graph graph = new Graph();

        graph.addEdge(a, b, 10);
        graph.addEdge(a, c, 2);
        graph.addEdge(c, b, 3);

        Route bfs = new BFS().findPath(graph, a, b);

        Route dijkstra = new Dijkstra()
            .findPath(graph, a, b);

        Route astar = new AStar(
            (node, goal) -> node.equals(goal) ? 0.0 : 2.0
        ).findPath(graph, a, b);

        assertEquals(10.0, bfs.totalDistanceKm());
        assertEquals(5.0, dijkstra.totalDistanceKm());
        assertEquals(5.0, astar.totalDistanceKm());

        assertEquals(List.of(a, c, b), dijkstra.path());
        assertEquals(List.of(a, c, b), astar.path());
    }

    @Test
    void shouldHandleParallelEdges() {

        Node a = new Node("A");
        Node b = new Node("B");

        Graph graph = new Graph();

        graph.addEdge(a, b, 10);
        graph.addEdge(a, b, 3);

        Route result = new Dijkstra()
            .findPath(graph, a, b);

        assertEquals(3.0, result.totalDistanceKm());
    }
}
