package com.parkinglot.feeCalculation;

import com.parkinglot.vehicle.VehicleType;

public interface CalculateFee {

    double calculateFee(long duration, VehicleType vehicleType);


}
