package com.collegetracker.model;

import java.sql.Date;

/** Immutable assignment data prepared for the dashboard view. */
public final class Assignment {
    private final int id;
    private final int courseId;
    private final String title;
    private final Date dueDate;
    private final boolean completed;
    private final String courseName;

    public Assignment(int id, int courseId, String title, Date dueDate,
            boolean completed, String courseName) {
        this.id = id;
        this.courseId = courseId;
        this.title = title;
        this.dueDate = dueDate;
        this.completed = completed;
        this.courseName = courseName;
    }

    public int getId() {
        return id;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getTitle() {
        return title;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public String getCourseName() {
        return courseName;
    }
}
