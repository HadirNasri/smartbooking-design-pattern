package com.smartbooking.adapter;

public class EmailAdapter implements NotificationSender {

    private final ExternalEmailApi emailApi = new ExternalEmailApi();

    @Override
    public void send(String destination, String message) {
        emailApi.sendMail(destination, message);
    }
}
