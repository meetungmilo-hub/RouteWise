package com.routewise.model;

import java.util.List;

public record Route(
    List<Node> path,
    List<Edge> edges,
    double totalDistanceKm,
    double optimizationScore,
    int visitedNodes,
    long executionTimeNanos
) {
    public Route {
        path = List.copyOf(path);
        edges = List.copyOf(edges);
    }

    public boolean isReachable() {
        return !path.isEmpty();
    }
}
