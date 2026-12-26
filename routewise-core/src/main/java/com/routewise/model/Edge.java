package com.routewise.model;

import java.util.Objects;

public record Edge(
    Node from,
    Node to,
    double distanceKm,
    double averageSpeedKmh,
    double tollFee
) {
    public Edge {
        Objects.requireNonNull(from);
        Objects.requireNonNull(to);

        if (!Double.isFinite(distanceKm)
                || distanceKm < 0) {
            throw new IllegalArgumentException(
                "Invalid distance"
            );
        }

        if (!Double.isFinite(averageSpeedKmh)
                || averageSpeedKmh <= 0) {
            throw new IllegalArgumentException(
                "Invalid speed"
            );
        }

        if (!Double.isFinite(tollFee) || tollFee < 0) {
            throw new IllegalArgumentException(
                "Invalid toll fee"
            );
        }
    }

    public Edge(Node from, Node to, double distanceKm) {
        this(from, to, distanceKm, 40.0, 0.0);
    }

    public double travelTimeHours() {
        return distanceKm / averageSpeedKmh;
    }

    public double travelTimeMinutes() {
        return travelTimeHours() * 60;
    }
}
