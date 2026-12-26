package com.routewise.graph;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import com.routewise.model.Edge;
import com.routewise.model.Node;

public class Graph {
    
    private final Map<Node, List<Edge>> adjacencyList
            = new HashMap<>();

    public void addNode(Node node) {
        Objects.requireNonNull(node);
        adjacencyList.putIfAbsent(node, new ArrayList<>());
    }

    public void addEdge(
            Node from, Node to, double distanceKm) {

        addEdge(from, to, distanceKm, 40.0, 0.0);
    }

    public void addEdge(
            Node from,
            Node to,
            double distanceKm,
            double speedKmh,
            double tollFee) {

        Edge edge = new Edge(
            from, to, distanceKm, speedKmh, tollFee
        );

        addNode(from);
        addNode(to);

        adjacencyList.get(from).add(edge);
    }

    public void addBidirectionalEdge(
            Node a, Node b, double distanceKm) {

        addBidirectionalEdge(a, b, distanceKm, 40.0, 0.0);
    }

    public void addBidirectionalEdge(
            Node a,
            Node b,
            double distanceKm,
            double speedKmh,
            double tollFee) {

        addEdge(a, b, distanceKm, speedKmh, tollFee);
        addEdge(b, a, distanceKm, speedKmh, tollFee);
    }    public List<Edge> getNeighbors(Node node) {
        return Collections.unmodifiableList(
            adjacencyList.getOrDefault(node, List.of())
        );
    }

    public Set<Node> getNodes() {
        return Collections.unmodifiableSet(
            adjacencyList.keySet()
        );
    }

    public boolean containsNode(Node node) {
        return adjacencyList.containsKey(node);
    }

    public int nodeCount() {
        return adjacencyList.size();
    }

    public int edgeCount() {
        return adjacencyList.values()
                .stream()
                .mapToInt(List::size)
                .sum();
    }
}
