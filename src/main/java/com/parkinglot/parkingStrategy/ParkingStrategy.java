package com.parkinglot.parkingStrategy;


import com.parkinglot.ParkingLot;
import com.parkinglot.ParkingSpot;
import com.parkinglot.vehicle.Vehicle;

public interface ParkingStrategy {
    ParkingSpot findSpot(Vehicle vehicle, ParkingLot parkingLot);
}