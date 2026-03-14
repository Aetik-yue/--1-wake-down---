package com.wakedown.courseschedule.dao;

import com.wakedown.courseschedule.model.Course;
import com.wakedown.courseschedule.util.DatabaseHelper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    public Long create(Course course) throws SQLException {
        String sql = """
            INSERT INTO courses (name, teacher, classroom, week_day, start_week, end_week, 
                                start_section, end_section, color, notes)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, course.getName());
            pstmt.setString(2, course.getTeacher());
            pstmt.setString(3, course.getClassroom());
            pstmt.setString(4, course.getWeekDay());
            pstmt.setInt(5, course.getStartWeek());
            pstmt.setInt(6, course.getEndWeek());
            pstmt.setInt(7, course.getStartSection());
            pstmt.setInt(8, course.getEndSection());
            pstmt.setString(9, course.getColor());
            pstmt.setString(10, course.getNotes());

            pstmt.executeUpdate();

            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getLong(1);
                }
            }
        }
        return null;
    }

    public void update(Course course) throws SQLException {
        String sql = """
            UPDATE courses SET name=?, teacher=?, classroom=?, week_day=?, 
                              start_week=?, end_week=?, start_section=?, end_section=?, 
                              color=?, notes=?
            WHERE id=?
            """;

        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, course.getName());
            pstmt.setString(2, course.getTeacher());
            pstmt.setString(3, course.getClassroom());
            pstmt.setString(4, course.getWeekDay());
            pstmt.setInt(5, course.getStartWeek());
            pstmt.setInt(6, course.getEndWeek());
            pstmt.setInt(7, course.getStartSection());
            pstmt.setInt(8, course.getEndSection());
            pstmt.setString(9, course.getColor());
            pstmt.setString(10, course.getNotes());
            pstmt.setLong(11, course.getId());

            pstmt.executeUpdate();
        }
    }

    public void delete(Long id) throws SQLException {
        String sql = "DELETE FROM courses WHERE id=?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
        }
    }

    public Course getById(Long id) throws SQLException {
        String sql = "SELECT * FROM courses WHERE id=?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setLong(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToCourse(rs);
                }
            }
        }
        return null;
    }

    public List<Course> getAll() throws SQLException {
        String sql = "SELECT * FROM courses ORDER BY week_day, start_section";
        List<Course> courses = new ArrayList<>();
        try (Statement stmt = DatabaseHelper.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                courses.add(mapResultSetToCourse(rs));
            }
        }
        return courses;
    }

    public List<Course> getByWeekDay(String weekDay) throws SQLException {
        String sql = "SELECT * FROM courses WHERE week_day=? ORDER BY start_section";
        List<Course> courses = new ArrayList<>();
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, weekDay);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    courses.add(mapResultSetToCourse(rs));
                }
            }
        }
        return courses;
    }

    private Course mapResultSetToCourse(ResultSet rs) throws SQLException {
        Course course = new Course();
        course.setId(rs.getLong("id"));
        course.setName(rs.getString("name"));
        course.setTeacher(rs.getString("teacher"));
        course.setClassroom(rs.getString("classroom"));
        course.setWeekDay(rs.getString("week_day"));
        course.setStartWeek(rs.getInt("start_week"));
        course.setEndWeek(rs.getInt("end_week"));
        course.setStartSection(rs.getInt("start_section"));
        course.setEndSection(rs.getInt("end_section"));
        course.setColor(rs.getString("color"));
        course.setNotes(rs.getString("notes"));
        return course;
    }
}
