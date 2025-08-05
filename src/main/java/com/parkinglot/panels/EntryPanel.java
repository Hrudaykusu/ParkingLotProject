package com.parkinglot.panels;


import com.parkinglot.ParkingLot;
import com.parkinglot.ParkingSpot;
import com.parkinglot.parkingStrategy.ParkingStrategy;
import com.parkinglot.parkingticket.ParkingTicket;
import com.parkinglot.vehicle.Vehicle;

public class EntryPanel {
    private ParkingStrategy strategy;
    //private final EntryDisplayPanel displayPanel;
    private int ticketCounter = 0;

    public EntryPanel(ParkingStrategy strategy) {
        this.strategy = strategy;
       // this.displayPanel = new EntryDisplayPanel();
    }

    public void changeStrategy(ParkingStrategy strategy) {
        this.strategy = strategy;
    }

    public ParkingTicket parkVehicle(Vehicle vehicle, ParkingLot parkingLot) {
        ParkingSpot spot = strategy.findSpot(vehicle, parkingLot);
        ParkingTicket ticket = null;
        if (spot != null) {
            spot.parkVehicle(vehicle);
            ticket = new ParkingTicket("TICKET-" + (++ticketCounter), vehicle, spot);
            parkingLot.issueTicket(ticket);
        }
        //displayPanel.displayTicketIssued(ticket);
        return ticket;
    }
}