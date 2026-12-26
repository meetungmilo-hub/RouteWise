
package com.routewise.algorithm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.function.ToDoubleBiFunction;

import com.routewise.cost.CostFunction;
import com.routewise.graph.Graph;
import com.routewise.model.Edge;
import com.routewise.model.Node;
import com.routewise.model.Route;

public class AStar implements PathFinder {

    private final ToDoubleBiFunction<Node, Node> heuristic;

    public AStar(
            ToDoubleBiFunction<Node, Node> heuristic) {

        this.heuristic = Objects.requireNonNull(heuristic);
    }

    private record State(
        Node node,
        double gScore,
        double fScore
    ) {}

    @Override
    public Route findPath(
            Graph graph,
            Node start,
            Node destination) {

        if (!graph.containsNode(start)
                || !graph.containsNode(destination)) {
            throw new IllegalArgumentException(
                "Invalid start or destination"
            );
        }

        long startTime = System.nanoTime();

        Map<Node, Double> gScores = new HashMap<>();
        Map<Node, Edge> previous = new HashMap<>();

        PriorityQueue<State> queue =
            new PriorityQueue<>(
                Comparator.comparingDouble(State::fScore)
            );

        gScores.put(start, 0.0);

        queue.offer(new State(
            start,
            0.0,
            estimate(start, destination)
        ));

        int visitedNodes = 0;

        while (!queue.isEmpty()) {

            State current = queue.poll();
            Node node = current.node();

            if (current.gScore() >
                    gScores.getOrDefault(
                        node, Double.POSITIVE_INFINITY
                    )) {
                continue;
            }

            visitedNodes++;

            if (node.equals(destination)) {
                break;
            }

            for (Edge edge : graph.getNeighbors(node)) {

                Node neighbor = edge.to();

                double tentativeG =
                    current.gScore() + edge.distanceKm();

                if (tentativeG < gScores.getOrDefault(
                        neighbor, Double.POSITIVE_INFINITY)) {

                    gScores.put(neighbor, tentativeG);
                    previous.put(neighbor, edge);

                    double fScore = tentativeG
                        + estimate(neighbor, destination);

                    queue.offer(new State(
                        neighbor,
                        tentativeG,
                        fScore
                    ));
                }
            }
        }

        double distance = gScores.getOrDefault(
            destination, Double.POSITIVE_INFINITY
        );

        List<Node> path = new ArrayList<>();
        List<Edge> edges = new ArrayList<>();

        if (Double.isFinite(distance)) {

            Node current = destination;

            while (!current.equals(start)) {
                path.add(current);
                Edge edge = previous.get(current);
                edges.add(edge);
                current = edge.from();
            }

            path.add(start);
            Collections.reverse(path);
            Collections.reverse(edges);
        }

        return new Route(
            path,
            edges,
            distance,
            distance,
            visitedNodes,
            System.nanoTime() - startTime
        );
    }

    // Distance heuristics cannot be added to arbitrary objective scores.
    @Override
    public Route findPath(
            Graph graph,
            Node start,
            Node destination,
            CostFunction costFunction) {

        return new Dijkstra().findPath(
            graph, start, destination, costFunction
        );
    }

    private double estimate(Node from, Node to) {

        double value = heuristic.applyAsDouble(from, to);

        if (!Double.isFinite(value) || value < 0) {
            throw new IllegalArgumentException(
                "Invalid heuristic value"
            );
        }

        return value;
    }
}
