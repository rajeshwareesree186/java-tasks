package training;

import java.sql.*;
import java.math.BigDecimal;

public class EnrollmentDAO {

    public void enrollStudent(int studentId, int courseId,
                              BigDecimal paid) throws SQLException {
        String sql = "INSERT INTO enrollments(student_id,course_id,amount_paid,enrollment_status) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            try {
                BigDecimal fee;
                String courseSql = "SELECT course_fee FROM courses WHERE course_id=?";

                try (PreparedStatement ps = con.prepareStatement(courseSql)) {
                    ps.setInt(1, courseId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException("Course not found");
                        }
                        fee = rs.getBigDecimal("course_fee");
                    }
                }

                String studentSql = "SELECT student_id FROM students WHERE student_id=?";
                try (PreparedStatement ps = con.prepareStatement(studentSql)) {
                    ps.setInt(1, studentId);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException("Student not found");
                        }
                    }
                }

                if (paid == null || paid.compareTo(BigDecimal.ZERO) < 0 ||
                        paid.compareTo(fee) > 0) {
                    throw new SQLException("Payment must be between 0 and course fee");
                }

                String status = paid.compareTo(fee) == 0 ? "Completed" : "Pending";

                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, studentId);
                    ps.setInt(2, courseId);
                    ps.setBigDecimal(3, paid);
                    ps.setString(4, status);
                    ps.executeUpdate();
                }

                con.commit();
                System.out.println("Enrollment successful");
            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public void displayEnrollments() throws SQLException {
        String sql = "SELECT s.student_name, c.course_name, e.amount_paid, " +
                "c.course_fee, (c.course_fee - e.amount_paid) AS pending_fee, " +
                "e.enrollment_status FROM enrollments e " +
                "JOIN students s ON e.student_id=s.student_id " +
                "JOIN courses c ON e.course_id=c.course_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(rs.getString("student_name") + " | " +
                        rs.getString("course_name") + " | Paid: " +
                        rs.getBigDecimal("amount_paid") + " | Pending: " +
                        rs.getBigDecimal("pending_fee") + " | " +
                        rs.getString("enrollment_status"));
            }
            if (!found) System.out.println("No enrollments found");
        }
    }

    public void displayPendingFees() throws SQLException {
        String sql = "SELECT s.student_name, c.course_name, " +
                "(c.course_fee - e.amount_paid) AS pending_fee " +
                "FROM enrollments e JOIN students s ON e.student_id=s.student_id " +
                "JOIN courses c ON e.course_id=c.course_id " +
                "WHERE e.amount_paid < c.course_fee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(rs.getString("student_name") + " | " +
                        rs.getString("course_name") + " | Pending: " +
                        rs.getBigDecimal("pending_fee"));
            }
            if (!found) System.out.println("No pending fees");
        }
    }

    public void totalCollectedPerCourse() throws SQLException {
        String sql = "SELECT c.course_name, COALESCE(SUM(e.amount_paid),0) AS total_collected " +
                "FROM courses c LEFT JOIN enrollments e ON c.course_id=e.course_id " +
                "GROUP BY c.course_id,c.course_name";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println(rs.getString("course_name") +
                        " | Total collected: " +
                        rs.getBigDecimal("total_collected"));
            }
        }
    }
}
