package com.collegetracker.model;

/** Immutable student profile data displayed by the dashboard view. */
public final class StudentProfile {
    private final String fullName;
    private final String email;

    public StudentProfile(String fullName, String email) {
        this.fullName = fullName;
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }
}
