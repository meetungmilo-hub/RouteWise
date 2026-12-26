
package com.routewise;

import java.util.Map;

import com.routewise.algorithm.AStar;
import com.routewise.algorithm.BFS;
import com.routewise.algorithm.Dijkstra;
import com.routewise.algorithm.PathFinder;
import com.routewise.graph.Graph;
import com.routewise.model.Node;
import com.routewise.model.Route;

public class App {

    public static void main(String[] args) {

        Node a = new Node("A");
        Node b = new Node("B");
        Node c = new Node("C");
        Node d = new Node("D");

        Graph graph = new Graph();

        graph.addBidirectionalEdge(a, b, 4);
        graph.addBidirectionalEdge(a, c, 2);
        graph.addBidirectionalEdge(b, c, 1);
        graph.addBidirectionalEdge(b, d, 3);
        graph.addBidirectionalEdge(c, d, 8);

        // Estimated distances to destination D
        Map<Node, Double> estimates = Map.of(
            a, 4.0,
            b, 2.0,
            c, 3.0,
            d, 0.0
        );

        PathFinder bfs = new BFS();
        PathFinder dijkstra = new Dijkstra();

        PathFinder astar = new AStar(
            (node, goal) -> goal.equals(d)
                ? estimates.getOrDefault(node, 0.0)
                : 0.0
        );

        compare("BFS", bfs, graph, a, d);
        compare("Dijkstra", dijkstra, graph, a, d);
        compare("A*", astar, graph, a, d);
    }

    private static void compare(
            String name,
            PathFinder finder,
            Graph graph,
            Node start,
            Node destination) {

        Route route = finder.findPath(
            graph, start, destination
        );

        System.out.println("\n=== " + name + " ===");

        System.out.println("Path: " +
            route.path().stream().map(Node::id).toList());

        System.out.println("Distance: " +
            route.totalDistanceKm() + " km");

        System.out.println("Visited: " +
            route.visitedNodes());

        System.out.printf(
            "Runtime: %.4f ms%n",
            route.executionTimeNanos() / 1_000_000.0
        );
    }
}
