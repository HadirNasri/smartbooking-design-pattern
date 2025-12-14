package com.smartbooking.strategy;

public class PaypalPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("[PaypalPayment] Paiement via PayPal : " + amount + " €");
    }
}
