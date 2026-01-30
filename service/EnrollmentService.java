package service;

import entity.Student;
import entity.Course;
import entity.Enrollment;
import exception.EntityNotFoundException;
import exception.InvalidInputException;

import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * EnrollmentService class - handles all enrollment-related operations
 * Demonstrates service layer pattern and exception handling
 */
public class EnrollmentService {
    private ArrayList<Enrollment> enrollments;
    private Scanner scanner;
    private StudentService studentService;
    private CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.enrollments = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public void enrollStudent() {
        try {
            System.out.print("\nEnter Student ID: ");
            String studentId = scanner.nextLine();

            Student student = studentService.findStudentById(studentId);
            if (student == null) {
                throw new EntityNotFoundException("Student", studentId);
            }

            System.out.print("Enter Course ID: ");
            String courseId = scanner.nextLine();

            Course course = courseService.findCourseById(courseId);
            if (course == null) {
                throw new EntityNotFoundException("Course", courseId);
            }

            if (!course.isActive()) {
                throw new InvalidInputException("Cannot enroll in an inactive course.");
            }

            if (!student.isActive()) {
                throw new InvalidInputException("Cannot enroll an inactive student.");
            }

            // Check if already enrolled
            for (Enrollment enrollment : enrollments) {
                if (enrollment.getStudentId().equals(studentId) && 
                    enrollment.getCourseId().equals(courseId) &&
                    enrollment.getStatus().equals("ACTIVE")) {
                    throw new InvalidInputException("Student is already enrolled in this course.");
                }
            }

            String currentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            Enrollment enrollment = new Enrollment(student, course, currentDate);
            enrollments.add(enrollment);

            System.out.println("\n✓ Student enrolled successfully!");
            enrollment.displayInfo(student, course);
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    public void viewStudentEnrollments() {
        try {
            System.out.print("\nEnter Student ID: ");
            String studentId = scanner.nextLine();

            Student student = studentService.findStudentById(studentId);
            if (student == null) {
                throw new EntityNotFoundException("Student", studentId);
            }

            ArrayList<Enrollment> studentEnrollments = new ArrayList<>();
            for (Enrollment enrollment : enrollments) {
                if (enrollment.getStudentId().equals(studentId)) {
                    studentEnrollments.add(enrollment);
                }
            }

            if (studentEnrollments.isEmpty()) {
                System.out.println("\nNo enrollments found for student: " + student.getDisplayName());
                return;
            }

            System.out.println("\n=== Enrollments for " + student.getDisplayName() + " ===");
            System.out.println("-------------------------------------------");
            for (Enrollment enrollment : studentEnrollments) {
                Course course = courseService.findCourseById(enrollment.getCourseId());
                if (course != null) {
                    enrollment.displayInfo(student, course);
                } else {
                    enrollment.displayInfo();
                }
                System.out.println("-------------------------------------------");
            }
        } catch (EntityNotFoundException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    public void viewCourseEnrollments() {
        try {
            System.out.print("\nEnter Course ID: ");
            String courseId = scanner.nextLine();

            Course course = courseService.findCourseById(courseId);
            if (course == null) {
                throw new EntityNotFoundException("Course", courseId);
            }

            ArrayList<Enrollment> courseEnrollments = new ArrayList<>();
            for (Enrollment enrollment : enrollments) {
                if (enrollment.getCourseId().equals(courseId)) {
                    courseEnrollments.add(enrollment);
                }
            }

            if (courseEnrollments.isEmpty()) {
                System.out.println("\nNo enrollments found for course: " + course.getCourseName());
                return;
            }

            System.out.println("\n=== Enrollments for " + course.getCourseName() + " ===");
            System.out.println("-------------------------------------------");
            for (Enrollment enrollment : courseEnrollments) {
                Student student = studentService.findStudentById(enrollment.getStudentId());
                if (student != null) {
                    enrollment.displayInfo(student, course);
                } else {
                    enrollment.displayInfo();
                }
                System.out.println("-------------------------------------------");
            }
        } catch (EntityNotFoundException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    public void updateEnrollmentStatus() {
        try {
            System.out.print("\nEnter Enrollment ID: ");
            String enrollmentId = scanner.nextLine();

            Enrollment enrollment = findEnrollmentById(enrollmentId);
            if (enrollment == null) {
                throw new EntityNotFoundException("Enrollment", enrollmentId);
            }

            System.out.println("\nCurrent Status: " + enrollment.getStatus());
            System.out.println("Select new status:");
            System.out.println("1. ACTIVE");
            System.out.println("2. COMPLETED");
            System.out.println("3. CANCELLED");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine();
            String newStatus = "";

            switch (choice) {
                case "1":
                    newStatus = "ACTIVE";
                    break;
                case "2":
                    newStatus = "COMPLETED";
                    break;
                case "3":
                    newStatus = "CANCELLED";
                    break;
                default:
                    throw new InvalidInputException("Invalid status choice.");
            }

            enrollment.setStatus(newStatus);
            System.out.println("\n✓ Enrollment status updated successfully!");
            
            // Display with full details
            Student student = studentService.findStudentById(enrollment.getStudentId());
            Course course = courseService.findCourseById(enrollment.getCourseId());
            if (student != null && course != null) {
                enrollment.displayInfo(student, course);
            } else {
                enrollment.displayInfo();
            }
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    public Enrollment findEnrollmentById(String id) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId().equals(id)) {
                return enrollment;
            }
        }
        return null;
    }

    public void viewAllEnrollments() {
        if (enrollments.isEmpty()) {
            System.out.println("\nNo enrollments found.");
            return;
        }

        System.out.println("\n=== All Enrollments ===");
        System.out.println("Total Enrollments: " + enrollments.size());
        System.out.println("-------------------------------------------");
        
        for (Enrollment enrollment : enrollments) {
            Student student = studentService.findStudentById(enrollment.getStudentId());
            Course course = courseService.findCourseById(enrollment.getCourseId());
            
            if (student != null && course != null) {
                enrollment.displayInfo(student, course);
            } else {
                enrollment.displayInfo();
            }
            System.out.println("-------------------------------------------");
        }
    }    public ArrayList<Enrollment> getAllEnrollments() {
        return enrollments;
    }
}