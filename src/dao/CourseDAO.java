package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Course;

public class CourseDAO {

    private Connection connection;

    public CourseDAO() {
        try {
            this.connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(CourseDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public int create(Course course) {
        try {
            String sql = "INSERT INTO courses (code, courseName, sks, semester) VALUES (?,?,?,?)";
            PreparedStatement stmt = this.connection.prepareStatement(sql);
            stmt.setString(1, course.getCode());
            stmt.setString(2, course.getCourseName());
            stmt.setInt(3, course.getSKS());
            stmt.setInt(4, course.getSemester());
            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
            return 0;
        }
    }

    public List<Course> getAll() {
        List<Course> courses = new ArrayList<>();

        try {
            String sql = "SELECT * FROM courses";
            PreparedStatement stmt = this.connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String code = rs.getString("code");
                String courseName = rs.getString("courseName");
                int sks = rs.getInt("sks");
                int semester = rs.getInt("semester");

                courses.add(new Course(code, courseName, sks, semester));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return courses;
    }

    public int update(Course course, String code) {
        try {
            String sql = "UPDATE courses SET courseName=?, sks=?, semester=? WHERE code=?";
            PreparedStatement stmt = this.connection.prepareStatement(sql);
            stmt.setString(1, course.getCourseName());
            stmt.setInt(2, course.getSKS());
            stmt.setInt(3, course.getSemester());
            stmt.setString(4, code);
            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
            return 0;
        }
    }

    public int delete(String code) {
        try {
            String sql = "DELETE FROM courses WHERE code=?";
            PreparedStatement stmt = this.connection.prepareStatement(sql);
            stmt.setString(1, code);
            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
            return 0;
        }
    }
    
    public Course search(String code) {
    Course course = null;
    try {
        String sql = "SELECT * FROM courses WHERE code=?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, code);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            String courseName = rs.getString("courseName");
            int sks = rs.getInt("sks");
            int semester = rs.getInt("semester");
            course = new Course(code, courseName, sks, semester);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return course;
    }   
    
    public int countCourse() {
    int total = 0;
    try {
        String sql = "SELECT COUNT(*) AS total FROM courses";
        PreparedStatement stmt = connection.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            total = rs.getInt("total");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return total;
}
    
    public List<Course> getCourse(int page, int limit) {
    List<Course> courses = new ArrayList<>();
    try {

        int offset = (page - 1) * limit;

        String sql = "SELECT * FROM courses LIMIT ? OFFSET ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, limit);
        stmt.setInt(2, offset);

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {

            String code = rs.getString("code");
            String courseName = rs.getString("courseName");
            int sks = rs.getInt("sks");
            int semester = rs.getInt("semester");

            courses.add(new Course(code, courseName, sks, semester));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return courses;
    }
}