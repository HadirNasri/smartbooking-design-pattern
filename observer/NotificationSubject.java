package com.smartbooking.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Sujet observé : notifie tous les observateurs (email, SMS, etc.)
 * quand un évènement important se produit (réservation confirmée, annulée...).
 */
public class NotificationSubject {

    private final List<NotificationObserver> observers = new ArrayList<>();

    public void attach(NotificationObserver observer) {
        observers.add(observer);
    }

    public void detach(NotificationObserver observer) {
        observers.remove(observer);
    }

    public void notifyAllObservers(String message) {
        for (NotificationObserver o : observers) {
            o.update(message);
        }
    }
}
