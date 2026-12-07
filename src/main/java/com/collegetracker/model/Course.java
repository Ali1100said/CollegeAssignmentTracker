package com.collegetracker.model;

/** Immutable course data owned by one authenticated student. */
public final class Course {
    private final int id;
    private final String name;

    public Course(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
