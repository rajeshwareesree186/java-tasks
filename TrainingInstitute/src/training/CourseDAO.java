package training;

import java.sql.*;
import java.util.HashMap;

import java.math.BigDecimal;

public class CourseDAO {

    public void insertCourse(Course c) throws SQLException {
        String sql = "INSERT INTO courses(course_name,course_fee,duration) VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getCourseName());
            ps.setBigDecimal(2, c.getCourseFee());
            ps.setInt(3, c.getDuration());
            ps.executeUpdate();
            System.out.println("Course inserted successfully");
        }
    }

    public HashMap<Integer, Course> getAllCourses() throws SQLException {
        HashMap<Integer, Course> map = new HashMap<>();
        String sql = "SELECT * FROM courses";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Course c = new Course(
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getBigDecimal("course_fee"),
                        rs.getInt("duration")
                );
                map.put(c.getCourseId(), c);
            }
        }
        return map;
    }

    public Course searchCourse(int id) throws SQLException {
        String sql = "SELECT * FROM courses WHERE course_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Course(
                            rs.getInt("course_id"),
                            rs.getString("course_name"),
                            rs.getBigDecimal("course_fee"),
                            rs.getInt("duration")
                    );
                }
            }
        }
        return null;
    }
}
