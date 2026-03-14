package com.wakedown.courseschedule.service;

import com.wakedown.courseschedule.dao.CourseDAO;
import com.wakedown.courseschedule.model.Course;

import java.sql.SQLException;
import java.util.List;

public class CourseService {
    private final CourseDAO courseDAO = new CourseDAO();

    public Long addCourse(Course course) throws SQLException {
        return courseDAO.create(course);
    }

    public void updateCourse(Course course) throws SQLException {
        courseDAO.update(course);
    }

    public void deleteCourse(Long id) throws SQLException {
        courseDAO.delete(id);
    }

    public Course getCourse(Long id) throws SQLException {
        return courseDAO.getById(id);
    }

    public List<Course> getAllCourses() throws SQLException {
        return courseDAO.getAll();
    }

    public List<Course> getCoursesByWeekDay(String weekDay) throws SQLException {
        return courseDAO.getByWeekDay(weekDay);
    }
}
