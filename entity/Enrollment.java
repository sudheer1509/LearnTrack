package entity;

import util.IdGenerator;

/**
 * Enrollment entity class
 * Represents a student's enrollment in a course
 */
public class Enrollment {
    private String id;
    private String studentId;
    private String courseId;
    private String enrollmentDate;
    private String status; // "ACTIVE", "COMPLETED", "CANCELLED"

    // Constructor with Student and Course objects
    public Enrollment(Student student, Course course, String enrollmentDate) {
        this.id = IdGenerator.getNextEnrollmentId();
        this.studentId = student.getId();
        this.courseId = course.getId();
        this.enrollmentDate = enrollmentDate;
        this.status = "ACTIVE";
    }

    // Constructor with IDs
    public Enrollment(String studentId, String courseId, String enrollmentDate) {
        this.id = IdGenerator.getNextEnrollmentId();
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = "ACTIVE";
    }

    // Setters
    public void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status cannot be empty");
        }
        this.status = status;
    }

    public void setEnrollmentDate(String enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getEnrollmentDate() {
        return enrollmentDate;
    }

    public String getStatus() {
        return status;
    }

    public void displayInfo() {
        System.out.println("Enrollment ID: " + id);
        System.out.println("Student ID: " + studentId);
        System.out.println("Course ID: " + courseId);
        System.out.println("Enrollment Date: " + enrollmentDate);
        System.out.println("Status: " + status);
    }

    // Overloaded method - display info with student and course details
    public void displayInfo(Student student, Course course) {
        System.out.println("Enrollment ID: " + id);
        System.out.println("Student: " + student.getDisplayName() + " (" + studentId + ")");
        System.out.println("Course: " + course.getCourseName() + " (" + courseId + ")");
        System.out.println("Enrollment Date: " + enrollmentDate);
        System.out.println("Status: " + status);
    }
}