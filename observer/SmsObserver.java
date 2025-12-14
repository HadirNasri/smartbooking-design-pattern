package com.smartbooking.observer;

public class SmsObserver implements NotificationObserver {

    private final String phone;

    public SmsObserver(String phone) {
        this.phone = phone;
    }

    @Override
    public void update(String message) {
        System.out.println("[SMS] Vers " + phone + " : " + message);
    }
}
