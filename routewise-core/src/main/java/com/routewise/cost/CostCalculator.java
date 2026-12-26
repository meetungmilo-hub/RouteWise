package com.routewise.cost;

import com.routewise.model.*;

import java.util.List;

public final class CostCalculator {

    private CostCalculator() {}

    public static RouteMetrics calculate(
            List<Edge> edges,
            VehicleProfile vehicle) {

        double distance = 0;
        double timeHours = 0;
        double toll = 0;

        for (Edge edge : edges) {
            distance += edge.distanceKm();
            timeHours += edge.travelTimeHours();
            toll += edge.tollFee();
        }

        double fuel = distance
            / vehicle.fuelEfficiencyKmPerLiter();

        double fuelCost = fuel
            * vehicle.fuelPricePerLiter();

        double operatingCost = distance
            * vehicle.operatingCostPerKm();

        double timeCost = timeHours
            * vehicle.valueOfTimePerHour();

        double co2 = fuel
            * vehicle.co2KgPerLiter();

        return new RouteMetrics(
            distance,
            timeHours * 60,
            fuel,
            fuelCost,
            toll,
            operatingCost,
            timeCost,
            co2
        );
    }
}
