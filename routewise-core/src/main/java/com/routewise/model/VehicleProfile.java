package com.routewise.model;

public record VehicleProfile(
    double fuelEfficiencyKmPerLiter,
    double fuelPricePerLiter,
    double operatingCostPerKm,
    double valueOfTimePerHour,
    double co2KgPerLiter
) {
    public VehicleProfile {

        if (!Double.isFinite(fuelEfficiencyKmPerLiter)
                || fuelEfficiencyKmPerLiter <= 0) {
            throw new IllegalArgumentException(
                "Invalid fuel efficiency"
            );
        }

        double[] values = {
            fuelPricePerLiter,
            operatingCostPerKm,
            valueOfTimePerHour,
            co2KgPerLiter
        };

        for (double value : values) {
            if (!Double.isFinite(value) || value < 0) {
                throw new IllegalArgumentException(
                    "Invalid vehicle parameter"
                );
            }
        }
    }
}
