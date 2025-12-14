package com.smartbooking;

import com.smartbooking.adapter.EmailAdapter;
import com.smartbooking.adapter.NotificationSender;
import com.smartbooking.decorator.BasicCleaningService;
import com.smartbooking.decorator.IService;
import com.smartbooking.decorator.IroningDecorator;
import com.smartbooking.factory.UserFactory;
import com.smartbooking.model.*;
import com.smartbooking.observer.EmailObserver;
import com.smartbooking.observer.NotificationSubject;
import com.smartbooking.service.BookingService;
import com.smartbooking.strategy.CardPayment;
import com.smartbooking.strategy.PaymentContext;

import java.time.LocalDateTime;

public class AppTest {

    public static void main(String[] args) {

        System.out.println("===== SMARTBOOKING DEMO =====");

        // 1) Création des utilisateurs via FACTORY METHOD
        User rawClient = UserFactory.createUser("client");
        User rawProvider = UserFactory.createUser("provider");

        // On cast vers les bonnes classes pour remplir les infos
        Client client = new Client(1L, "Hadir", "hadir@test.com", "99999999");
        Provider provider = new Provider(1L, "Mohamed", "mohamed@test.com", "12345678", "Ménage");

        System.out.println("Client créé via factory : " + rawClient.getClass().getSimpleName());
        System.out.println("Provider créé via factory : " + rawProvider.getClass().getSimpleName());

        // 2) Catégorie + Service de base
        ServiceCategory cleaning = new ServiceCategory(
                1L,
                "Ménage",
                "Services de nettoyage"
        );

        Service baseService = new Service(
                1L,
                "Nettoyage appartement",
                cleaning,
                provider,
                50.0,
                90,
                "Nettoyage complet avec produits inclus",
                true
        );

        // 3) DECORATOR : ajouter une option "Repassage"
        IService cleaningService = new BasicCleaningService();
        cleaningService = new IroningDecorator(cleaningService); // on ajoute un supplément

        System.out.println("\n--- SERVICE AVEC DECORATOR ---");
        System.out.println("Description : " + cleaningService.getDescription());
        System.out.println("Prix total : " + cleaningService.cost() + " €");

        // 4) BOOKING : créer une réservation
        BookingService bookingService = new BookingService();

        LocalDateTime slot = LocalDateTime.of(2025, 12, 20, 10, 0);

        Booking booking = bookingService.createBooking(client, baseService, slot);
        System.out.println("\n--- RÉSERVATION ---");
        System.out.println("Réservation créée : " + booking);

        // 5) STRATEGY : choisir un mode de paiement (Carte)
        PaymentContext paymentContext = new PaymentContext();
        paymentContext.setStrategy(new CardPayment());

        System.out.println("\n--- PAIEMENT (STRATEGY) ---");
        paymentContext.executePayment(cleaningService.cost()); // on paie le prix décoré

        // 6) Confirmer la réservation
        bookingService.confirmBooking(booking.getId());
        System.out.println("Réservation confirmée : " + booking);

        // 7) OBSERVER : système de notifications
        NotificationSubject notificationSubject = new NotificationSubject();
        notificationSubject.attach(new EmailObserver(client.getEmail()));
        notificationSubject.attach(new EmailObserver(provider.getEmail()));

        System.out.println("\n--- NOTIFICATIONS (OBSERVER) ---");
        notificationSubject.notifyAllObservers(
                "Votre réservation du " + slot + " pour le service '" +
                        baseService.getName() + "' a été confirmée."
        );

        // 8) ADAPTER : utiliser un adaptateur pour envoyer un email via une pseudo API externe
        NotificationSender emailSender = new EmailAdapter();
        System.out.println("\n--- ENVOI EMAIL (ADAPTER) ---");
        emailSender.send(client.getEmail(),
                "Bonjour " + client.getName() +
                        ",\nVotre réservation SmartBooking est confirmée.\nMerci !");

        System.out.println("\n===== FIN DEMO SMARTBOOKING =====");
    }
}
