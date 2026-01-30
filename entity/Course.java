package entity;

import util.IdGenerator;

/**
 * Course entity class
 * Represents a training course in the LearnTrack system
 */
public class Course {
    private String id;
    private String courseName;
    private String description;
    private int durationInWeeks;
    private boolean active;

    // Default Constructor
    public Course() {
        this.id = IdGenerator.getNextCourseId();
        this.courseName = "Default Course";
        this.description = "No description";
        this.durationInWeeks = 12;
        this.active = true;
    }

    // Parameterized Constructor
    public Course(String courseName, String description, int durationInWeeks, boolean active) {
        this.id = IdGenerator.getNextCourseId();
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = active;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty or null");
        }
        this.courseName = courseName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDurationInWeeks(int durationInWeeks) {
        if (durationInWeeks <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        this.durationInWeeks = durationInWeeks;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getDescription() {
        return description;
    }

    public int getDurationInWeeks() {
        return durationInWeeks;
    }

    public boolean isActive() {
        return active;
    }

    public void displayInfo() {
        System.out.println("Course ID: " + id);
        System.out.println("Course Name: " + courseName);
        System.out.println("Description: " + description);
        System.out.println("Duration: " + durationInWeeks + " weeks");
        System.out.println("Status: " + (active ? "Active" : "Inactive"));
    }
}