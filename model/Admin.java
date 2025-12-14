package com.smartbooking.model;

public class Admin extends User {

    public Admin() {}

    public Admin(Long id, String name, String email, String phone) {
        super(id, name, email, phone);
    }

    @Override
    public String toString() {
        return "Admin{" + name + "}";
    }
}
