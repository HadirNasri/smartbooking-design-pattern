package com.smartbooking.model;

/**
 * Représente une catégorie de service :
 * - Exemple : Coiffure, Ménage, Coaching, Maintenance...
 */
public class ServiceCategory {

    private Long id;
    private String name;
    private String description;

    public ServiceCategory() {
    }

    public ServiceCategory(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "ServiceCategory{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
