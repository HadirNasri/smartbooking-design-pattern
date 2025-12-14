package com.smartbooking.model;

/**
 * Représente un service concret proposé sur la plateforme :
 * - Ex : "Nettoyage appartement 2 pièces"
 * - avec un prestataire, une catégorie, un prix de base, une durée...
 */
public class Service {

    private Long id;
    private String name;
    private ServiceCategory category;
    private Provider provider;
    private double basePrice;
    private int durationInMinutes;
    private String description;
    private boolean active;

    public Service() {
    }

    public Service(Long id,
                   String name,
                   ServiceCategory category,
                   Provider provider,
                   double basePrice,
                   int durationInMinutes,
                   String description,
                   boolean active) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.provider = provider;
        this.basePrice = basePrice;
        this.durationInMinutes = durationInMinutes;
        this.description = description;
        this.active = active;
    }

    // Getters / setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ServiceCategory getCategory() {
        return category;
    }

    public void setCategory(ServiceCategory category) {
        this.category = category;
    }

    public Provider getProvider() {
        return provider;
    }

    public void setProvider(Provider provider) {
        this.provider = provider;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Le prix ne peut pas être négatif");
        }
        this.basePrice = basePrice;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    public void setDurationInMinutes(int durationInMinutes) {
        if (durationInMinutes <= 0) {
            throw new IllegalArgumentException("La durée doit être positive");
        }
        this.durationInMinutes = durationInMinutes;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Service{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category=" + (category != null ? category.getName() : "none") +
                ", provider=" + (provider != null ? provider.getName() : "none") +
                ", basePrice=" + basePrice +
                ", durationInMinutes=" + durationInMinutes +
                '}';
    }
}
