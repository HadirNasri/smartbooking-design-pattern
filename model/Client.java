package com.smartbooking.model;

public class Client extends User {

    public Client() {}

    public Client(Long id, String name, String email, String phone) {
        super(id, name, email, phone);
    }

    @Override
    public String toString() {
        return "Client{" + name + "}";
    }
}
