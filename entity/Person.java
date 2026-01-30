package entity;

import util.IdGenerator;

/**
 * Base class representing a Person
 * Demonstrates inheritance - Student and Trainer can extend this class
 */
public class Person {
    private String id;
    private String firstName;
    private String lastName;
    private String email;

    // Default constructor
    public Person() {
        this.id = IdGenerator.getNextPersonId();
        this.firstName = "John";
        this.lastName = "Doe";
        this.email = "john.doe@learntrack.com";
    }

    // Constructor Overloading - parameterized Constructor with email
    public Person(String firstName, String lastName, String email) {
        this.id = IdGenerator.getNextPersonId();
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // Constructor Overloading - parameterized Constructor without email
    public Person(String firstName, String lastName) {
        this.id = IdGenerator.getNextPersonId();
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = "default@learntrack.com";
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be empty or null");
        }
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be empty or null");
        }
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email address");
        }
        this.email = email;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    // Method that can be overridden - Polymorphism
    public String getDisplayName() {
        return firstName + " " + lastName;
    }

    public void displayInfo() {
        System.out.println("Person ID: " + id);
        System.out.println("Name: " + getDisplayName());
        System.out.println("Email: " + email);
    }
}