
package com.routewise.model;

import java.util.List;

public record Route(
    List<Node> path,
    double totalDistanceKm,
    int visitedNodes,
    long executionTimeNanos
) {
    public Route {
        path = List.copyOf(path);
    }

    public boolean isReachable() {
        return !path.isEmpty();
    }
}
