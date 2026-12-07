package com.collegetracker;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Timestamp;
import java.time.Instant;

import javax.mail.MessagingException;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.collegetracker.security.PasswordHasher;

class PasswordSecurityTest {
    @BeforeAll
    static void initializeDatabase() throws Exception {
        System.setProperty("TRACKER_DB_URL",
                "jdbc:hsqldb:mem:tracker-tests;shutdown=false");
        DatabaseSetup.initialize();
    }

    @Test
    void registrationAndResetStoreAdaptiveBcryptHashes() throws Exception {
        CapturingMailService mail = new CapturingMailService();
        StudentDao dao = new StudentDao();
        AuthService auth = new AuthService(dao, mail);

        auth.register("bcrypt-user", "initial-password", "bcrypt@example.test");
        String registeredHash = dao.findLogin("bcrypt-user").passwordHash();
        assertTrue(registeredHash.startsWith("$2a$"));
        assertNotEquals("initial-password", registeredHash);

        auth.requestPasswordReset("bcrypt@example.test");
        assertTrue(auth.resetPassword("bcrypt@example.test", mail.resetCode,
                "replacement-password"));
        String resetHash = dao.findLogin("bcrypt-user").passwordHash();
        assertTrue(resetHash.startsWith("$2a$"));
        assertNotEquals(registeredHash, resetHash);
        assertNotNull(auth.authenticate("bcrypt-user", "replacement-password"));
    }

    @Test
    void successfulLegacyLoginMigratesHashButWrongPasswordDoesNot()
            throws Exception {
        PasswordHasher hasher = new PasswordHasher();
        StudentDao dao = new StudentDao();
        String legacyHash = hasher.legacySha256("legacy-password");
        dao.createUnverified("legacy-user", legacyHash, null, "unused",
                Timestamp.from(Instant.now().plusSeconds(900)));
        AuthService auth = new AuthService(dao, new CapturingMailService());

        assertFalse(auth.authenticate("legacy-user", "wrong-password") != null);
        assertTrue(dao.findLogin("legacy-user").passwordHash().equals(legacyHash));

        assertNotNull(auth.authenticate("legacy-user", "legacy-password"));
        String migratedHash = dao.findLogin("legacy-user").passwordHash();
        assertTrue(migratedHash.startsWith("$2a$"));
        assertTrue(hasher.matches("legacy-password", migratedHash));
    }

    private static final class CapturingMailService extends MailService {
        private String resetCode;

        @Override
        public void sendVerificationCode(String recipient, String code)
                throws MessagingException {
        }

        @Override
        public void sendPasswordResetCode(String recipient, String code)
                throws MessagingException {
            resetCode = code;
        }
    }
}
