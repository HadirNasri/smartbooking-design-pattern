package com.smartbooking.factory;

import com.smartbooking.model.Admin;
import com.smartbooking.model.Client;
import com.smartbooking.model.Provider;
import com.smartbooking.model.User;

/**
 * Pattern Factory Method :
 * centralise la création des différents types d'utilisateurs.
 */
public class UserFactory {

    public static User createUser(String role) {
        if (role == null) {
            throw new IllegalArgumentException("Role cannot be null");
        }

        String normalized = role.toLowerCase();

        switch (normalized) {
            case "client":
                return new Client();
            case "provider":
                return new Provider();
            case "admin":
                return new Admin();
            default:
                throw new IllegalArgumentException("Unknown role: " + role);
        }
    }
}
