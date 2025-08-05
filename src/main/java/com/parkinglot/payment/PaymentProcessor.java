package com.parkinglot.payment;

public interface PaymentProcessor {
    void processPayment(double amount);
}