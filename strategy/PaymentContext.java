package com.smartbooking.strategy;

/**
 * Contexte qui applique le pattern Strategy :
 * il dépend d'une interface (DIP) et peut changer de stratégie dynamiquement.
 */
public class PaymentContext {

    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void executePayment(double amount) {
        if (strategy == null) {
            throw new IllegalStateException("Aucune stratégie de paiement définie");
        }
        strategy.pay(amount);
    }
}
