package com.collegetracker.service;

import java.sql.SQLException;

import com.collegetracker.CourseDao;

/** Business operations for student-owned courses. */
public final class CourseService {
    private final CourseDao courseDao;

    public CourseService() {
        this(new CourseDao());
    }

    CourseService(CourseDao courseDao) {
        this.courseDao = courseDao;
    }

    public void add(int studentId, String name) throws SQLException {
        courseDao.add(studentId, normalizedName(name));
    }

    public boolean update(int studentId, int courseId, String name)
            throws SQLException {
        return courseDao.update(studentId, courseId, normalizedName(name));
    }

    public boolean delete(int studentId, int courseId) throws SQLException {
        return courseDao.delete(studentId, courseId);
    }

    private String normalizedName(String name) {
        if (name == null || name.isBlank() || name.length() > 150) {
            throw new IllegalArgumentException("Invalid course name.");
        }
        return name.trim();
    }
}
