package entity;

import util.IdGenerator;

/**
 * Trainer class - Inherits from Person class
 * Demonstrates inheritance (optional entity)
 */
public class Trainer extends Person {
    
    private String specialization;
    private int experience; // years of experience
    private boolean active;

    // Default Constructor
    public Trainer() {
        super();
        this.specialization = "General";
        this.experience = 0;
        this.active = true;
    }

    // Parameterized Constructor
    public Trainer(String firstName, String lastName, String email, String specialization, int experience) {
        super(firstName, lastName, email);
        this.specialization = specialization;
        this.experience = experience;
        this.active = true;
    }

    // Setters
    public void setSpecialization(String specialization) {
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new IllegalArgumentException("Specialization cannot be empty or null");
        }
        this.specialization = specialization;
    }

    public void setExperience(int experience) {
        if (experience < 0) {
            throw new IllegalArgumentException("Experience cannot be negative");
        }
        this.experience = experience;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Getters
    public String getSpecialization() {
        return specialization;
    }

    public int getExperience() {
        return experience;
    }

    public boolean isActive() {
        return active;
    }

    // Overriding - method overriding (Polymorphism)
    @Override
    public String getDisplayName() {
        return "Trainer " + getFirstName() + " " + getLastName();
    }

    @Override
    public void displayInfo() {
        System.out.println("Trainer ID: " + getId());
        System.out.println("Name: " + getDisplayName());
        System.out.println("Email: " + getEmail());
        System.out.println("Specialization: " + specialization);
        System.out.println("Experience: " + experience + " years");
        System.out.println("Active: " + (active ? "Yes" : "No"));
    }
}