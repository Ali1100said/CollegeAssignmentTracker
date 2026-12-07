package com.collegetracker.security;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Hashes new passwords with bcrypt and recognizes the legacy unsalted SHA-256
 * representation so an account can be upgraded after a successful login.
 */
public final class PasswordHasher {
    private static final int BCRYPT_COST = 12;

    public String hash(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt(BCRYPT_COST));
    }

    public boolean matches(String password, String storedHash) {
        if (!isBcrypt(storedHash)) {
            return false;
        }
        try {
            return BCrypt.checkpw(password, storedHash);
        } catch (IllegalArgumentException invalidHash) {
            return false;
        }
    }

    public boolean matchesLegacySha256(String password, String storedHash) {
        if (storedHash == null || isBcrypt(storedHash)) {
            return false;
        }
        return MessageDigest.isEqual(
                legacySha256(password).getBytes(StandardCharsets.UTF_8),
                storedHash.getBytes(StandardCharsets.UTF_8));
    }

    public boolean isBcrypt(String storedHash) {
        return storedHash != null
                && (storedHash.startsWith("$2a$")
                    || storedHash.startsWith("$2b$")
                    || storedHash.startsWith("$2y$"));
    }

    /** Visible for migration tests and one-time legacy fixtures. */
    public String legacySha256(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return Base64.getEncoder().encodeToString(
                    digest.digest(value.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
