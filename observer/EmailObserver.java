package com.smartbooking.observer;

public class EmailObserver implements NotificationObserver {

    private final String email;

    public EmailObserver(String email) {
        this.email = email;
    }

    @Override
    public void update(String message) {
        System.out.println("[EMAIL] Vers " + email + " : " + message);
    }
}
