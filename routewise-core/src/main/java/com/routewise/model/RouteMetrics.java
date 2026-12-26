package com.routewise.model;

public record RouteMetrics(
    double distanceKm,
    double travelTimeMinutes,
    double fuelLiters,
    double fuelCost,
    double tollFee,
    double operatingCost,
    double timeCost,
    double co2Kg
) {
    public double directCost() {
        return fuelCost + tollFee;
    }

    public double totalVehicleCost() {
        return directCost() + operatingCost;
    }

    public double economicCost() {
        return totalVehicleCost() + timeCost;
    }
}
