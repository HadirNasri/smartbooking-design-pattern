package com.smartbooking.model;

import java.time.LocalDateTime;

/**
 * Représente une réservation d'un service par un client, à une date/heure donnée.
 */
public class Booking {

    private Long id;
    private Client client;
    private Service service;
    private LocalDateTime slot;
    private boolean confirmed;

    public Booking() {
    }

    public Booking(Long id, Client client, Service service, LocalDateTime slot) {
        this.id = id;
        this.client = client;
        this.service = service;
        this.slot = slot;
        this.confirmed = false;
    }

    // Getters / setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Service getService() {
        return service;
    }

    public void setService(Service service) {
        this.service = service;
    }

    public LocalDateTime getSlot() {
        return slot;
    }

    public void setSlot(LocalDateTime slot) {
        this.slot = slot;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public void setConfirmed(boolean confirmed) {
        this.confirmed = confirmed;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", client=" + (client != null ? client.getName() : "none") +
                ", service=" + (service != null ? service.getName() : "none") +
                ", slot=" + slot +
                ", confirmed=" + confirmed +
                '}';
    }
}
