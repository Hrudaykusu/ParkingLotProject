package com.parkinglot.parkingStrategy;


import com.parkinglot.ParkingFloor;
import com.parkinglot.ParkingLot;
import com.parkinglot.ParkingSpot;
import com.parkinglot.vehicle.Vehicle;

public class NearestAvailableSpotStrategy implements ParkingStrategy {
  @Override
  public ParkingSpot findSpot(Vehicle vehicle, ParkingLot parkingLot) {
    for (ParkingFloor floor : parkingLot.getFloors()) {
      if (floor.isUnderMaintenance()) continue;
      ParkingSpot spot = floor.getAvailableSpot(vehicle);
      if (spot != null) return spot;
    }
    return null;
  }
}
