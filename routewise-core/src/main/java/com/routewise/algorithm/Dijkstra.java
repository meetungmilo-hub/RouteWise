
package com.routewise.algorithm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

import com.routewise.graph.Graph;
import com.routewise.model.Edge;
import com.routewise.model.Node;
import com.routewise.model.Route;

public class Dijkstra implements PathFinder {

    private record State(
        Node node,
        double distance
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

        Map<Node, Double> distances = new HashMap<>();
        Map<Node, Edge> previous = new HashMap<>();

        PriorityQueue<State> queue =
            new PriorityQueue<>(
                Comparator.comparingDouble(State::distance)
            );

        distances.put(start, 0.0);
        queue.offer(new State(start, 0.0));

        int visitedNodes = 0;

        while (!queue.isEmpty()) {

            State current = queue.poll();
            Node node = current.node();

            if (current.distance() >
                    distances.getOrDefault(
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

                double candidate =
                    current.distance() + edge.distanceKm();

                if (candidate < distances.getOrDefault(
                        neighbor, Double.POSITIVE_INFINITY)) {

                    distances.put(neighbor, candidate);
                    previous.put(neighbor, edge);

                    queue.offer(
                        new State(neighbor, candidate)
                    );
                }
            }
        }

        double distance = distances.getOrDefault(
            destination, Double.POSITIVE_INFINITY
        );

        List<Node> path = new ArrayList<>();

        if (Double.isFinite(distance)) {

            Node current = destination;

            while (!current.equals(start)) {
                path.add(current);
                current = previous.get(current).from();
            }

            path.add(start);
            Collections.reverse(path);
        }

        return new Route(
            path,
            distance,
            visitedNodes,
            System.nanoTime() - startTime
        );
    }
}
