package com.routewise.algorithm;

import com.routewise.cost.CostFunction;
import com.routewise.graph.Graph;
import com.routewise.model.*;

import java.util.*;

public class Dijkstra implements PathFinder {

    private record State(
        Node node,
        double cost
    ) {}

    @Override
    public Route findPath(
            Graph graph,
            Node start,
            Node destination,
            CostFunction costFunction) {

        Objects.requireNonNull(costFunction);

        if (!graph.containsNode(start)
                || !graph.containsNode(destination)) {
            throw new IllegalArgumentException(
                "Invalid start or destination"
            );
        }

        long startTime = System.nanoTime();

        Map<Node, Double> costs = new HashMap<>();
        Map<Node, Edge> previous = new HashMap<>();

        PriorityQueue<State> queue =
            new PriorityQueue<>(
                Comparator.comparingDouble(State::cost)
            );

        costs.put(start, 0.0);
        queue.offer(new State(start, 0.0));

        int visitedNodes = 0;

        while (!queue.isEmpty()) {

            State current = queue.poll();
            Node node = current.node();

            if (current.cost() > costs.getOrDefault(
                    node, Double.POSITIVE_INFINITY)) {
                continue;
            }

            visitedNodes++;

            if (node.equals(destination)) {
                break;
            }

            for (Edge edge : graph.getNeighbors(node)) {

                double weight = costFunction.weight(edge);

                if (!Double.isFinite(weight)
                        || weight < 0) {
                    throw new IllegalArgumentException(
                        "Invalid edge weight"
                    );
                }

                double candidate = current.cost() + weight;

                if (candidate < costs.getOrDefault(
                        edge.to(), Double.POSITIVE_INFINITY)) {

                    costs.put(edge.to(), candidate);
                    previous.put(edge.to(), edge);

                    queue.offer(
                        new State(edge.to(), candidate)
                    );
                }
            }
        }

        double score = costs.getOrDefault(
            destination, Double.POSITIVE_INFINITY
        );

        List<Node> path = new ArrayList<>();
        List<Edge> edges = new ArrayList<>();

        double distance = Double.POSITIVE_INFINITY;

        if (Double.isFinite(score)) {

            Node current = destination;
            distance = 0;

            while (!current.equals(start)) {

                path.add(current);

                Edge edge = previous.get(current);

                edges.add(edge);
                distance += edge.distanceKm();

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
            score,
            visitedNodes,
            System.nanoTime() - startTime
        );
    }
}
