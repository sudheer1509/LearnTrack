package entity;

import util.IdGenerator;

/**
 * Student class - Inherits from Person class
 * Demonstrates inheritance and polymorphism
 */
public class Student extends Person {
    
    private String batch;
    private boolean active;

    // Default Constructor
    public Student() {
        super();
        // Override the Person ID with Student-specific ID
        setId(IdGenerator.getNextStudentId());
        this.batch = "Java Track";
        this.active = true;
    }

    // Constructor Overloading - parameterized Constructor with email
    public Student(String firstName, String lastName, String email, String batch, boolean active) {
        super(firstName, lastName, email);
        // Override the Person ID with Student-specific ID
        setId(IdGenerator.getNextStudentId());
        this.batch = batch;
        this.active = active;
    }

    // Constructor Overloading - parameterized Constructor without email
    public Student(String firstName, String lastName, String batch, boolean active) {
        super(firstName, lastName);
        // Override the Person ID with Student-specific ID
        setId(IdGenerator.getNextStudentId());
        this.batch = batch;
        this.active = active;
    }

    // Setters
    public void setBatch(String batch) {
        if (batch == null || batch.trim().isEmpty()) {
            throw new IllegalArgumentException("Batch cannot be empty or null");
        }
        this.batch = batch;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Getters
    public String getBatch() {
        return batch;
    }

    public boolean isActive() {
        return active;
    }

    // Overriding - overriding method defined in Person class (Polymorphism)
    @Override
    public String getDisplayName() {
        return getFirstName() + " " + getLastName() + " (" + getId() + ")";
    }

    @Override
    public void displayInfo() {
        System.out.println("Student ID: " + getId());
        System.out.println("Name: " + getDisplayName());
        System.out.println("Email: " + getEmail());
        System.out.println("Batch: " + batch);
        System.out.println("Active: " + (active ? "Yes" : "No"));
    }
}