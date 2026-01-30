import entity.Student;
import service.StudentService;
import service.CourseService;
import service.EnrollmentService;
import java.util.Scanner;

// mkdir bin
// dir /b /s *.java > sources.txt
// javac -d bin @sources.txt
// java -cp bin UI

/**
 * Main class - Entry point for LearnTrack Application
 * Console-based menu system for managing students, courses, and enrollments
 */
class UI {
    private static Scanner scanner = new Scanner(System.in);
    private static StudentService studentService = new StudentService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║   Welcome to LearnTrack System!    ║");
        System.out.println("╚════════════════════════════════════╝");

        boolean running = true;

        while (running) {
            displayMainMenu();
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        studentManagementMenu();
                        break;
                    case "2":
                        courseManagementMenu();
                        break;
                    case "3":
                        enrollmentManagementMenu();
                        break;
                    case "0":
                        running = false;
                        System.out.println("\n╔════════════════════════════════════╗");
                        System.out.println("║  Thank you for using LearnTrack!  ║");
                        System.out.println("╚════════════════════════════════════╝");
                        break;
                    default:
                        System.out.println("\n✗ Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("\n✗ An unexpected error occurred: " + e.getMessage());
                System.out.println("Please try again.");
            }
        }

        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║          MAIN MENU                 ║");
        System.out.println("╠════════════════════════════════════╣");
        System.out.println("║ 1. Student Management              ║");
        System.out.println("║ 2. Course Management               ║");
        System.out.println("║ 3. Enrollment Management           ║");
        System.out.println("║ 0. Exit                            ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.print("Enter your choice: ");
    }    private static void studentManagementMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n╔════════════════════════════════════╗");
            System.out.println("║      STUDENT MANAGEMENT            ║");
            System.out.println("╠════════════════════════════════════╣");
            System.out.println("║ 1. Add New Student                 ║");
            System.out.println("║ 2. View All Students               ║");
            System.out.println("║ 3. Search Student by ID            ║");
            System.out.println("║ 4. Deactivate Student              ║");
            System.out.println("║ 0. Back to Main Menu               ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        studentService.addStudent();
                        break;
                    case "2":
                        studentService.viewAllStudents();
                        break;
                    case "3":
                        studentService.searchStudentById();
                        break;
                    case "4":
                        studentService.deactivateStudent();
                        break;
                    case "0":
                        back = true;
                        break;
                    default:
                        System.out.println("\n✗ Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("\n✗ An error occurred: " + e.getMessage());
            }
        }
    }   
    private static void courseManagementMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n╔════════════════════════════════════╗");
            System.out.println("║       COURSE MANAGEMENT            ║");
            System.out.println("╠════════════════════════════════════╣");
            System.out.println("║ 1. Add New Course                  ║");
            System.out.println("║ 2. View All Courses                ║");
            System.out.println("║ 3. Activate/Deactivate Course      ║");
            System.out.println("║ 0. Back to Main Menu               ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        courseService.addCourse();
                        break;
                    case "2":
                        courseService.viewAllCourses();
                        break;
                    case "3":
                        courseService.toggleCourseStatus();
                        break;
                    case "0":
                        back = true;
                        break;
                    default:
                        System.out.println("\n✗ Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("\n✗ An error occurred: " + e.getMessage());
            }
        }
    }    
    private static void enrollmentManagementMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n╔════════════════════════════════════╗");
            System.out.println("║    ENROLLMENT MANAGEMENT           ║");
            System.out.println("╠════════════════════════════════════╣");
            System.out.println("║ 1. Enroll Student in Course        ║");
            System.out.println("║ 2. View Student Enrollments        ║");
            System.out.println("║ 3. Mark Enrollment Status          ║");
            System.out.println("║ 0. Back to Main Menu               ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        enrollmentService.enrollStudent();
                        break;
                    case "2":
                        enrollmentService.viewStudentEnrollments();
                        break;
                    case "3":
                        enrollmentService.updateEnrollmentStatus();
                        break;
                    case "0":
                        back = true;
                        break;
                    default:
                        System.out.println("\n✗ Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("\n✗ An error occurred: " + e.getMessage());
            }
        }
    }
}