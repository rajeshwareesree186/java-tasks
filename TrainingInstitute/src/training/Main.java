package training;

import java.util.Scanner;
import java.math.BigDecimal;
import java.sql.SQLException;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final TrainingService service = new TrainingService();

    public static void main(String[] args) {
        while (true) {
            try {
                System.out.println("\n===== TRAINING INSTITUTE MANAGEMENT =====");
                System.out.println("1. Insert Student");
                System.out.println("2. Insert Course");
                System.out.println("3. Enroll Student");
                System.out.println("4. Display All Students");
                System.out.println("5. Display All Courses");
                System.out.println("6. Search Student by ID");
                System.out.println("7. Update Student");
                System.out.println("8. Delete Student");
                System.out.println("9. Display Student Enrollments");
                System.out.println("10. Display Pending Fees");
                System.out.println("11. Total Amount Collected Per Course");
                System.out.println("12. Exit");
                System.out.print("Enter choice: ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1: insertStudent(); break;
                    case 2: insertCourse(); break;
                    case 3: enrollStudent(); break;
                    case 4: service.showStudents(); break;
                    case 5: service.showCourses(); break;
                    case 6:
                        System.out.print("Enter student ID: ");
                        service.searchStudent(Integer.parseInt(sc.nextLine()));
                        break;
                    case 7: updateStudent(); break;
                    case 8:
                        System.out.print("Enter student ID: ");
                        service.deleteStudent(Integer.parseInt(sc.nextLine()));
                        break;
                    case 9: service.showEnrollments(); break;
                    case 10: service.showPendingFees(); break;
                    case 11: service.showTotalCollected(); break;
                    case 12:
                        System.out.println("Application closed");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void insertStudent() throws SQLException {
        System.out.print("Student name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Phone: ");
        String phone = sc.nextLine();
        System.out.print("Department: ");
        String department = sc.nextLine();

        service.addStudent(new Student(0, name, email, phone, department));
    }

    private static void insertCourse() throws SQLException {
        System.out.print("Course name: ");
        String name = sc.nextLine();
        System.out.print("Course fee: ");
        BigDecimal fee = new BigDecimal(sc.nextLine());
        System.out.print("Duration in months: ");
        int duration = Integer.parseInt(sc.nextLine());

        service.addCourse(new Course(0, name, fee, duration));
    }

    private static void enrollStudent() throws SQLException {
        System.out.print("Student ID: ");
        int studentId = Integer.parseInt(sc.nextLine());
        System.out.print("Course ID: ");
        int courseId = Integer.parseInt(sc.nextLine());
        System.out.print("Amount paid: ");
        BigDecimal paid = new BigDecimal(sc.nextLine());

        service.enrollStudent(studentId, courseId, paid);
    }

    private static void updateStudent() throws SQLException {
        System.out.print("Student ID: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("New name: ");
        String name = sc.nextLine();
        System.out.print("New email: ");
        String email = sc.nextLine();
        System.out.print("New phone: ");
        String phone = sc.nextLine();
        System.out.print("New department: ");
        String department = sc.nextLine();

        service.updateStudent(new Student(id, name, email, phone, department));
    }
}
