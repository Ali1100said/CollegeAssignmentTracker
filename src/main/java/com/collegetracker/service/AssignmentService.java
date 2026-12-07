package com.collegetracker.service;

import java.sql.Date;
import java.sql.SQLException;

import com.collegetracker.AssignmentDao;

/** Business operations for assignments, including validation and ownership. */
public final class AssignmentService {
    private final AssignmentDao assignmentDao;

    public AssignmentService() {
        this(new AssignmentDao());
    }

    AssignmentService(AssignmentDao assignmentDao) {
        this.assignmentDao = assignmentDao;
    }

    public boolean add(int studentId, int courseId, String title, String dueDate)
            throws SQLException {
        return assignmentDao.add(studentId, courseId, normalizedTitle(title),
                parseDate(dueDate));
    }

    public boolean update(int studentId, int assignmentId, int courseId,
                          String title, String dueDate) throws SQLException {
        return assignmentDao.update(studentId, assignmentId, courseId,
                normalizedTitle(title), parseDate(dueDate));
    }

    public boolean setCompleted(int studentId, int assignmentId,
                                boolean completed) throws SQLException {
        return assignmentDao.setCompleted(studentId, assignmentId, completed);
    }

    public boolean delete(int studentId, int assignmentId) throws SQLException {
        return assignmentDao.delete(studentId, assignmentId);
    }

    private String normalizedTitle(String title) {
        if (title == null || title.isBlank() || title.length() > 200) {
            throw new IllegalArgumentException("Invalid assignment title.");
        }
        return title.trim();
    }

    private Date parseDate(String dueDate) {
        return dueDate == null || dueDate.isBlank()
                ? null : Date.valueOf(dueDate);
    }
}
