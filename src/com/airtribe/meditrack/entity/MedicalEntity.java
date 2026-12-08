
package com.airtribe.meditrack.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

public abstract class MedicalEntity implements Serializable {

    private final int id;
    private final LocalDateTime createdAt;
    private boolean active;

    // Constructor
    protected MedicalEntity(int id) {

        this.id = id;
        this.createdAt = LocalDateTime.now();
        this.active = true;
    }

    // Getters
    public int getId() {
        return id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public boolean isActive() {
        return active;
    }

    // Update active status
    public void setActive(boolean active) {
        this.active = active;
    }

    // Common method
    public void displayEntityInfo() {

        System.out.println("Entity ID: " + id);
        System.out.println("Created At: " + createdAt);
        System.out.println("Active: " + active);
    }

    // Abstract method
    public abstract String getEntityType();
}
