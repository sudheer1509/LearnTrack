package service;

import entity.Student;
import exception.EntityNotFoundException;
import exception.InvalidInputException;
import util.InputValidator;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * StudentService class - handles all student-related operations
 * Demonstrates service layer pattern and method overloading
 */
public class StudentService {
    private ArrayList<Student> students;
    private Scanner scanner;

    public StudentService() {
        this.students = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    // Add student with console input
    public void addStudent() {
        try {
            System.out.println("\n=== Add New Student ===");
            System.out.print("Enter First Name: ");
            String firstName = scanner.nextLine();

            System.out.print("Enter Last Name: ");
            String lastName = scanner.nextLine();

            System.out.print("Enter Email: ");
            String email = scanner.nextLine();

            System.out.print("Enter Batch/Track: ");
            String batch = scanner.nextLine();

            // Validate inputs
            if (!InputValidator.isValidString(firstName)) {
                throw new InvalidInputException("First Name", "cannot be empty");
            }
            if (!InputValidator.isValidString(lastName)) {
                throw new InvalidInputException("Last Name", "cannot be empty");
            }
            if (!InputValidator.isValidEmail(email)) {
                throw new InvalidInputException("Email", "invalid format");
            }
            if (!InputValidator.isValidString(batch)) {
                throw new InvalidInputException("Batch", "cannot be empty");
            }

            Student student = new Student(firstName, lastName, email, batch, true);
            students.add(student);

            System.out.println("\n✓ Student added successfully!");
            System.out.println("Student ID: " + student.getId());
        } catch (InvalidInputException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    // Method Overloading - add student with parameters (no console input)
    public void addStudent(String firstName, String lastName, String email, String batch) throws InvalidInputException {
        if (!InputValidator.isValidString(firstName)) {
            throw new InvalidInputException("First Name", "cannot be empty");
        }
        if (!InputValidator.isValidString(lastName)) {
            throw new InvalidInputException("Last Name", "cannot be empty");
        }
        if (!InputValidator.isValidEmail(email)) {
            throw new InvalidInputException("Email", "invalid format");
        }
        if (!InputValidator.isValidString(batch)) {
            throw new InvalidInputException("Batch", "cannot be empty");
        }

        Student student = new Student(firstName, lastName, email, batch, true);
        students.add(student);
    }

    // Method Overloading - add student without email
    public void addStudent(String firstName, String lastName, String batch) throws InvalidInputException {
        if (!InputValidator.isValidString(firstName)) {
            throw new InvalidInputException("First Name", "cannot be empty");
        }
        if (!InputValidator.isValidString(lastName)) {
            throw new InvalidInputException("Last Name", "cannot be empty");
        }
        if (!InputValidator.isValidString(batch)) {
            throw new InvalidInputException("Batch", "cannot be empty");
        }

        Student student = new Student(firstName, lastName, batch, true);
        students.add(student);
    }

    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("\nNo students found.");
            return;
        }

        System.out.println("\n=== All Students ===");
        System.out.println("Total Students: " + students.size());
        System.out.println("-------------------------------------------");
        
        for (Student student : students) {
            student.displayInfo();
            System.out.println("-------------------------------------------");
        }
    }

    public void searchStudentById() {
        try {
            System.out.print("\nEnter Student ID: ");
            String id = scanner.nextLine();

            Student student = findStudentById(id);
            if (student == null) {
                throw new EntityNotFoundException("Student", id);
            }

            System.out.println("\n=== Student Found ===");
            student.displayInfo();
        } catch (EntityNotFoundException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    public void updateStudent() {
        try {
            System.out.print("\nEnter Student ID to update: ");
            String id = scanner.nextLine();

            Student student = findStudentById(id);
            if (student == null) {
                throw new EntityNotFoundException("Student", id);
            }

            System.out.println("\nCurrent Details:");
            student.displayInfo();

            System.out.println("\n--- Update Student Details (press Enter to skip) ---");
            
            System.out.print("New First Name [" + student.getFirstName() + "]: ");
            String firstName = scanner.nextLine();
            if (InputValidator.isValidString(firstName)) {
                student.setFirstName(firstName);
            }

            System.out.print("New Last Name [" + student.getLastName() + "]: ");
            String lastName = scanner.nextLine();
            if (InputValidator.isValidString(lastName)) {
                student.setLastName(lastName);
            }

            System.out.print("New Email [" + student.getEmail() + "]: ");
            String email = scanner.nextLine();
            if (InputValidator.isValidString(email)) {
                if (!InputValidator.isValidEmail(email)) {
                    throw new InvalidInputException("Email", "invalid format");
                }
                student.setEmail(email);
            }

            System.out.print("New Batch [" + student.getBatch() + "]: ");
            String batch = scanner.nextLine();
            if (InputValidator.isValidString(batch)) {
                student.setBatch(batch);
            }

            System.out.println("\n✓ Student updated successfully!");
            student.displayInfo();
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    public void deactivateStudent() {
        try {
            System.out.print("\nEnter Student ID to deactivate: ");
            String id = scanner.nextLine();

            Student student = findStudentById(id);
            if (student == null) {
                throw new EntityNotFoundException("Student", id);
            }

            student.setActive(false);
            System.out.println("\n✓ Student deactivated successfully!");
            student.displayInfo();
        } catch (EntityNotFoundException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    // Method to remove student (delete)
    public void removeStudent() {
        try {
            System.out.print("\nEnter Student ID to remove: ");
            String id = scanner.nextLine();

            Student student = findStudentById(id);
            if (student == null) {
                throw new EntityNotFoundException("Student", id);
            }

            System.out.print("Are you sure you want to remove this student? (yes/no): ");
            String confirmation = scanner.nextLine();

            if (confirmation.equalsIgnoreCase("yes")) {
                students.remove(student);
                System.out.println("\n✓ Student removed successfully!");
            } else {
                System.out.println("\n✗ Operation cancelled.");
            }
        } catch (EntityNotFoundException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    public Student findStudentById(String id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }
        return null;
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    // List active students only
    public void listActiveStudents() {
        System.out.println("\n=== Active Students ===");
        boolean found = false;
        for (Student student : students) {
            if (student.isActive()) {
                student.displayInfo();
                System.out.println("-------------------------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No active students found.");
        }
    }
}