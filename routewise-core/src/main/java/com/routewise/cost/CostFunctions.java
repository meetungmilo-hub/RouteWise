package com.routewise.cost;

import com.routewise.model.*;

import java.util.List;

public final class CostFunctions {

    private CostFunctions() {}

    public static CostFunction shortest() {
        return Edge::distanceKm;
    }

    public static CostFunction fastest() {
        return Edge::travelTimeMinutes;
    }

    public static CostFunction cheapest(
            VehicleProfile vehicle) {

        return edge -> CostCalculator
            .calculate(List.of(edge), vehicle)
            .directCost();
    }

    public static CostFunction balanced(
            VehicleProfile vehicle,
            double distanceWeight,
            double timeWeight,
            double costWeight) {

        double sum = distanceWeight
                   + timeWeight
                   + costWeight;

        if (!Double.isFinite(sum)
                || distanceWeight < 0
                || timeWeight < 0
                || costWeight < 0
                || sum <= 0) {
            throw new IllegalArgumentException(
                "Invalid weights"
            );
        }

        return edge -> {

            RouteMetrics metrics =
                CostCalculator.calculate(
                    List.of(edge), vehicle
                );

            return
                (distanceWeight / sum)
                    * (metrics.distanceKm() / 10.0)

                + (timeWeight / sum)
                    * (metrics.travelTimeMinutes() / 30.0)

                + (costWeight / sum)
                    * (metrics.directCost() / 100.0);
        };
    }

    public static CostFunction economic(
            VehicleProfile vehicle) {

        return edge -> CostCalculator
            .calculate(List.of(edge), vehicle)
            .economicCost();
    }
}
