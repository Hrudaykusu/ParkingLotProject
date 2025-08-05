package com.parkinglot.parkingStrategy;



import com.parkinglot.ParkingFloor;
import com.parkinglot.ParkingLot;
import com.parkinglot.ParkingSpot;
import com.parkinglot.vehicle.Vehicle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class RandomSpotStrategy implements ParkingStrategy {
  @Override
  public ParkingSpot findSpot(Vehicle vehicle, ParkingLot parkingLot) {
    List<ParkingFloor> floors = new ArrayList<>(parkingLot.getFloors());
    Collections.shuffle(floors);
    for (ParkingFloor floor : floors) {
      if (floor.isUnderMaintenance()) continue;
      ParkingSpot spot = floor.getAvailableSpot(vehicle);
      if (spot != null) return spot;
    }
    return null;
  }
}