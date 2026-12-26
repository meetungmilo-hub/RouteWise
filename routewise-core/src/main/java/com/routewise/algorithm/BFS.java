
package com.routewise.algorithm;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import com.routewise.cost.CostFunction;
import com.routewise.graph.Graph;
import com.routewise.model.Edge;
import com.routewise.model.Node;
import com.routewise.model.Route;

public class BFS implements PathFinder {

    @Override
    public Route findPath(
            Graph graph,
            Node start,
            Node destination,
            CostFunction ignored) {

        if (!graph.containsNode(start)
                || !graph.containsNode(destination)) {
            throw new IllegalArgumentException(
                "Invalid start or destination"
            );
        }

        long startTime = System.nanoTime();

        Queue<Node> queue = new ArrayDeque<>();
        Set<Node> visited = new HashSet<>();
        Map<Node, Edge> previous = new HashMap<>();

        queue.offer(start);
        visited.add(start);

        int visitedNodes = 0;

        while (!queue.isEmpty()) {

            Node current = queue.poll();
            visitedNodes++;

            if (current.equals(destination)) {
                break;
            }

            for (Edge edge : graph.getNeighbors(current)) {

                Node neighbor = edge.to();

                if (visited.add(neighbor)) {
                    previous.put(neighbor, edge);
                    queue.offer(neighbor);
                }
            }
        }

        List<Node> path = new ArrayList<>();
        List<Edge> edges = new ArrayList<>();
        double distance = Double.POSITIVE_INFINITY;

        if (visited.contains(destination)) {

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
            path.isEmpty()
                ? Double.POSITIVE_INFINITY
                : edges.size(),
            visitedNodes,
            System.nanoTime() - startTime
        );
    }
}
