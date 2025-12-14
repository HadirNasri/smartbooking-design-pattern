package com.smartbooking.service;

import com.smartbooking.model.Booking;
import com.smartbooking.model.Client;
import com.smartbooking.model.Provider;
import com.smartbooking.model.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Service métier qui gère les réservations en mémoire.
 * Dans un vrai projet on aurait une base de données + repository.
 */
public class BookingService {

    private final List<Booking> bookings = new ArrayList<>();
    private long nextId = 1L;

    /**
     * Crée une nouvelle réservation si le créneau est disponible
     * pour le prestataire du service.
     */
    public Booking createBooking(Client client,
                                 Service service,
                                 LocalDateTime slot) {

        if (client == null) {
            throw new IllegalArgumentException("Client ne peut pas être null");
        }
        if (service == null) {
            throw new IllegalArgumentException("Service ne peut pas être null");
        }
        if (slot == null) {
            throw new IllegalArgumentException("Créneau ne peut pas être null");
        }

        if (!isSlotAvailable(service.getProvider(), slot)) {
            throw new IllegalStateException("Créneau déjà réservé pour ce prestataire");
        }

        Booking booking = new Booking(nextId++, client, service, slot);
        bookings.add(booking);
        return booking;
    }

    /**
     * Vérifie si un prestataire est libre à un créneau donné.
     */
    public boolean isSlotAvailable(Provider provider, LocalDateTime slot) {
        for (Booking b : bookings) {
            if (b.getService() != null
                    && b.getService().getProvider() != null
                    && b.getService().getProvider().getId().equals(provider.getId())
                    && b.getSlot().equals(slot)
                    && b.isConfirmed()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Confirme une réservation (par exemple après paiement).
     */
    public void confirmBooking(Long bookingId) {
        Booking booking = findById(bookingId);
        if (booking == null) {
            throw new IllegalArgumentException("Booking introuvable avec id = " + bookingId);
        }
        booking.setConfirmed(true);
    }

    /**
     * Annule une réservation.
     */
    public void cancelBooking(Long bookingId) {
        Booking booking = findById(bookingId);
        if (booking != null) {
            bookings.remove(booking);
        }
    }

    /**
     * Liste les réservations d'un client.
     */
    public List<Booking> getBookingsForClient(Client client) {
        List<Booking> result = new ArrayList<>();
        for (Booking b : bookings) {
            if (b.getClient() != null
                    && b.getClient().getId() != null
                    && b.getClient().getId().equals(client.getId())) {
                result.add(b);
            }
        }
        return result;
    }

    /**
     * Liste les réservations d'un prestataire.
     */
    public List<Booking> getBookingsForProvider(Provider provider) {
        List<Booking> result = new ArrayList<>();
        for (Booking b : bookings) {
            if (b.getService() != null
                    && b.getService().getProvider() != null
                    && b.getService().getProvider().getId() != null
                    && b.getService().getProvider().getId().equals(provider.getId())) {
                result.add(b);
            }
        }
        return result;
    }

    /**
     * Petit helper interne pour retrouver une réservation par id.
     */
    private Booking findById(Long id) {
        for (Booking b : bookings) {
            if (b.getId() != null && b.getId().equals(id)) {
                return b;
            }
        }
        return null;
    }
}
