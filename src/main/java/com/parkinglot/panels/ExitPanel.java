package com.parkinglot.panels;


import com.parkinglot.feeCalculation.CalculateFee;
import com.parkinglot.parkingticket.ParkingTicket;
import com.parkinglot.payment.PaymentProcessor;

public class ExitPanel {
    private final PaymentProcessor paymentProcessor;

    private final CalculateFee calculateFee;

    public ExitPanel(PaymentProcessor paymentProcessor, CalculateFee calculateFee) {
        this.paymentProcessor = paymentProcessor;
        this.calculateFee = calculateFee;
    }

    public void unparkVehicle(ParkingTicket ticket) {
        if (ticket == null || ticket.getSpot() == null) return;

        long duration = (System.currentTimeMillis() - ticket.getEntryTime()) / 1000; // seconds
        double cost = calculateFee.calculateFee(duration, ticket.getVehicle().getType());
        ticket.getSpot().removeVehicle();

        paymentProcessor.processPayment(cost);
       // displayPanel.displayCost(ticket.getVehicle(), cost);
    }
}