package com.smartbooking.adapter;

public class ExternalEmailApi {

    public void sendMail(String mailTo, String body) {
        System.out.println("[ExternalEmailApi] Envoi mail à " + mailTo + " : " + body);
    }
}
