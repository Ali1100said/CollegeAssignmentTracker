package com.collegetracker.service;

import java.sql.SQLException;

import com.collegetracker.StudentDao;

/** Business operation for updating the authenticated student's profile. */
public final class ProfileService {
    private final StudentDao studentDao;

    public ProfileService() {
        this(new StudentDao());
    }

    ProfileService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public boolean update(int studentId, String fullName, String email)
            throws SQLException {
        if (fullName == null || fullName.isBlank() || fullName.length() > 150) {
            throw new IllegalArgumentException("Invalid full name.");
        }
        if (email == null || email.isBlank() || email.length() > 255) {
            throw new IllegalArgumentException("Invalid email address.");
        }
        return studentDao.updateProfile(studentId, fullName.trim(),
                email.trim().toLowerCase());
    }
}
