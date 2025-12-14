package com.smartbooking.model;

public class Provider extends User {

    private String speciality;

    public Provider() {}

    public Provider(Long id, String name, String email, String phone, String speciality) {
        super(id, name, email, phone);
        this.speciality = speciality;
    }

    public String getSpeciality() { return speciality; }
    public void setSpeciality(String speciality) { this.speciality = speciality; }

    @Override
    public String toString() {
        return "Provider{" + name + ", speciality=" + speciality + "}";
    }
}
