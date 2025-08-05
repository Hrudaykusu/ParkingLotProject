package com.parkinglot.feeCalculation;

import com.parkinglot.vehicle.VehicleType;

public class FeeCalculationTime implements CalculateFee{
    @Override
    public double calculateFee(long duration, VehicleType vehicleType) {
        if(vehicleType.equals(VehicleType.CAR)) {;
            return duration * 5.0; // Example rate for cars
        } else if(vehicleType.equals(VehicleType.BUS)) {
            return duration * 10.0; // Example rate for bikes
        } else if(vehicleType.equals(VehicleType.TRUCK)) {
            return duration * 15.0; // Example rate for trucks
        }
        return 5.0; // Default rate for unknown vehicle types
    }
}
