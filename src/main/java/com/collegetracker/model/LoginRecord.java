package com.collegetracker.model;

/** Authentication data loaded by the service layer; never exposed to a JSP. */
public record LoginRecord(int id, String passwordHash, String email,
                          boolean emailVerified) {
}
