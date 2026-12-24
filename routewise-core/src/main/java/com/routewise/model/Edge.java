package com.routewise.model;

public record Edge (Node from,Node to, double distanceKm){
    public Edge{
        if (from == null || to == null){
            throw new IllegalArgumentException(
                "Nodes must not be null"
            );
        }
        if (!Double.isFinite(distanceKm) || distanceKm < 0){
            throw new IllegalArgumentException(
                "Distance must be finite and non-negative"
            );
        }
    }
}
