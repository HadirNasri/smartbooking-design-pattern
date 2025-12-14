package com.smartbooking.strategy;

public class CardPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("[CardPayment] Paiement par carte : " + amount + " €");
    }
}
