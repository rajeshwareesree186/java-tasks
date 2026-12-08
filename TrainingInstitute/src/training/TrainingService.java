package training;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.math.BigDecimal;

public class TrainingService {
    private final StudentDAO studentDAO = new StudentDAO();
    private final CourseDAO courseDAO = new CourseDAO();
    private final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    private ArrayList<Student> students = new ArrayList<>();
    private HashMap<Integer, Course> courses = new HashMap<>();

    public void refreshStudents() throws SQLException {
        students = studentDAO.getAllStudents();
    }

    public void refreshCourses() throws SQLException {
        courses = courseDAO.getAllCourses();
    }

    public void addStudent(Student s) throws SQLException {
        if (s.getStudentName().isBlank() || s.getEmail().isBlank() ||
                s.getPhone().isBlank() || s.getDepartment().isBlank()) {
            System.out.println("All student fields are required");
            return;
        }
        studentDAO.insertStudent(s);
        refreshStudents();
    }

    public void showStudents() throws SQLException {
        refreshStudents();
        if (students.isEmpty()) {
            System.out.println("No students found");
            return;
        }
        for (Student s : students) s.display();
    }

    public void searchStudent(int id) throws SQLException {
        Student s = studentDAO.searchStudent(id);
        if (s == null) System.out.println("Student not found");
        else s.display();
    }

    public void updateStudent(Student s) throws SQLException {
        boolean updated = studentDAO.updateStudent(s);
        System.out.println(updated ? "Student updated" : "Student not found");
        if (updated) refreshStudents();
    }

    public void deleteStudent(int id) throws SQLException {
        try {
            boolean deleted = studentDAO.deleteStudent(id);
            if (deleted) {
                System.out.println("Student deleted");
                refreshStudents();
            } else {
                System.out.println("Student not found");
            }
        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())) {
                System.out.println("Cannot delete: student has enrollment records");
            } else {
                throw e;
            }
        }
    }

    public void addCourse(Course c) throws SQLException {
        if (c.getCourseName().isBlank() ||
                c.getCourseFee().compareTo(BigDecimal.ZERO) < 0 ||
                c.getDuration() <= 0) {
            System.out.println("Invalid course details");
            return;
        }
        courseDAO.insertCourse(c);
        refreshCourses();
    }

    public void showCourses() throws SQLException {
        refreshCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found");
            return;
        }
        for (Course c : courses.values()) c.display();
    }

    public void enrollStudent(int studentId, int courseId,
                              BigDecimal paid) throws SQLException {
        enrollmentDAO.enrollStudent(studentId, courseId, paid);
    }

    public void showEnrollments() throws SQLException {
        enrollmentDAO.displayEnrollments();
    }

    public void showPendingFees() throws SQLException {
        enrollmentDAO.displayPendingFees();
    }

    public void showTotalCollected() throws SQLException {
        enrollmentDAO.totalCollectedPerCourse();
    }
}
