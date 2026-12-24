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

    public void addEdge(Node from, Node to, double distanceKm) {
        Edge edge = new Edge(from, to, distanceKm);

        addNode(from);
        addNode(to);

        adjacencyList.get(from).add(edge);
    }

    public void addBidirectionalEdge(
            Node a, Node b, double distanceKm) {

        addEdge(a, b, distanceKm);
        addEdge(b, a, distanceKm);
    }

    public List<Edge> getNeighbors(Node node) {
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
