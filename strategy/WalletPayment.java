package com.smartbooking.strategy;

public class WalletPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("[WalletPayment] Paiement depuis le wallet : " + amount + " €");
    }
}
