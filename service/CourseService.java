package service;

import entity.Course;
import exception.EntityNotFoundException;
import exception.InvalidInputException;
import util.InputValidator;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * CourseService class - handles all course-related operations
 * Demonstrates service layer pattern and method overloading
 */
public class CourseService {
    private ArrayList<Course> courses;
    private Scanner scanner;

    public CourseService() {
        this.courses = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    // Add course with console input
    public void addCourse() {
        try {
            System.out.println("\n=== Add New Course ===");
            System.out.print("Enter Course Name: ");
            String courseName = scanner.nextLine();

            System.out.print("Enter Course Description: ");
            String description = scanner.nextLine();

            System.out.print("Enter Duration (in weeks): ");
            String durationStr = scanner.nextLine();

            // Validate inputs
            if (!InputValidator.isValidString(courseName)) {
                throw new InvalidInputException("Course Name", "cannot be empty");
            }
            if (!InputValidator.isValidInteger(durationStr)) {
                throw new InvalidInputException("Duration", "must be a valid number");
            }

            int duration = Integer.parseInt(durationStr);
            if (!InputValidator.isPositiveNumber(duration)) {
                throw new InvalidInputException("Duration", "must be positive");
            }

            Course course = new Course(courseName, description, duration, true);
            courses.add(course);

            System.out.println("\n✓ Course added successfully!");
            System.out.println("Course ID: " + course.getId());
        } catch (InvalidInputException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("\n✗ Error: Invalid duration. Please enter a number.");
        } catch (IllegalArgumentException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    // Method Overloading - add course with parameters (no console input)
    public void addCourse(String courseName, String description, int durationInWeeks) throws InvalidInputException {
        if (!InputValidator.isValidString(courseName)) {
            throw new InvalidInputException("Course Name", "cannot be empty");
        }
        if (!InputValidator.isPositiveNumber(durationInWeeks)) {
            throw new InvalidInputException("Duration", "must be positive");
        }

        Course course = new Course(courseName, description, durationInWeeks, true);
        courses.add(course);
    }

    public void viewAllCourses() {
        if (courses.isEmpty()) {
            System.out.println("\nNo courses found.");
            return;
        }

        System.out.println("\n=== All Courses ===");
        System.out.println("Total Courses: " + courses.size());
        System.out.println("-------------------------------------------");
        
        for (Course course : courses) {
            course.displayInfo();
            System.out.println("-------------------------------------------");
        }
    }

    public void updateCourse() {
        try {
            System.out.print("\nEnter Course ID to update: ");
            String id = scanner.nextLine();

            Course course = findCourseById(id);
            if (course == null) {
                throw new EntityNotFoundException("Course", id);
            }

            System.out.println("\nCurrent Details:");
            course.displayInfo();

            System.out.println("\n--- Update Course Details (press Enter to skip) ---");
            
            System.out.print("New Course Name [" + course.getCourseName() + "]: ");
            String courseName = scanner.nextLine();
            if (InputValidator.isValidString(courseName)) {
                course.setCourseName(courseName);
            }

            System.out.print("New Description [" + course.getDescription() + "]: ");
            String description = scanner.nextLine();
            if (InputValidator.isValidString(description)) {
                course.setDescription(description);
            }

            System.out.print("New Duration (in weeks) [" + course.getDurationInWeeks() + "]: ");
            String durationStr = scanner.nextLine();
            if (InputValidator.isValidString(durationStr)) {
                if (!InputValidator.isValidInteger(durationStr)) {
                    throw new InvalidInputException("Duration", "must be a valid number");
                }
                int duration = Integer.parseInt(durationStr);
                if (!InputValidator.isPositiveNumber(duration)) {
                    throw new InvalidInputException("Duration", "must be positive");
                }
                course.setDurationInWeeks(duration);
            }

            System.out.println("\n✓ Course updated successfully!");
            course.displayInfo();
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    public void toggleCourseStatus() {
        try {
            System.out.print("\nEnter Course ID: ");
            String id = scanner.nextLine();

            Course course = findCourseById(id);
            if (course == null) {
                throw new EntityNotFoundException("Course", id);
            }

            course.setActive(!course.isActive());
            System.out.println("\n✓ Course status updated!");
            course.displayInfo();
        } catch (EntityNotFoundException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    // Method to remove course (delete)
    public void removeCourse() {
        try {
            System.out.print("\nEnter Course ID to remove: ");
            String id = scanner.nextLine();

            Course course = findCourseById(id);
            if (course == null) {
                throw new EntityNotFoundException("Course", id);
            }

            System.out.print("Are you sure you want to remove this course? (yes/no): ");
            String confirmation = scanner.nextLine();

            if (confirmation.equalsIgnoreCase("yes")) {
                courses.remove(course);
                System.out.println("\n✓ Course removed successfully!");
            } else {
                System.out.println("\n✗ Operation cancelled.");
            }
        } catch (EntityNotFoundException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    public Course findCourseById(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return course;
            }
        }
        return null;
    }

    public ArrayList<Course> getAllCourses() {
        return courses;
    }

    // List active courses only
    public void listActiveCourses() {
        System.out.println("\n=== Active Courses ===");
        boolean found = false;
        for (Course course : courses) {
            if (course.isActive()) {
                course.displayInfo();
                System.out.println("-------------------------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No active courses found.");
        }
    }
}