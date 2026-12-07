package com.collegetracker;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.Base64;

import javax.mail.MessagingException;

import com.collegetracker.model.LoginRecord;
import com.collegetracker.security.PasswordHasher;

public class AuthService {
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final long TOKEN_LIFETIME_SECONDS = 900;

    private final StudentDao studentDao;
    private final MailService mailService;
    private final PasswordHasher passwordHasher;

    public AuthService() {
        this(new StudentDao(), new MailService(), new PasswordHasher());
    }

    AuthService(StudentDao studentDao, MailService mailService) {
        this(studentDao, mailService, new PasswordHasher());
    }

    AuthService(StudentDao studentDao, MailService mailService,
                PasswordHasher passwordHasher) {
        this.studentDao = studentDao;
        this.mailService = mailService;
        this.passwordHasher = passwordHasher;
    }

    public void register(String username, String password, String email)
            throws SQLException, MessagingException {
        validateRegistration(username, password, email);
        String token = generateToken();
        Timestamp expires = Timestamp.from(
            Instant.now().plusSeconds(TOKEN_LIFETIME_SECONDS));
        Integer studentId = studentDao.createUnverified(
            username, passwordHasher.hash(password), email, hashToken(token), expires);
        if (studentId == null) throw new SQLException("Student was not created.");
        try {
            mailService.sendVerificationCode(email, token);
        } catch (MessagingException e) {
            studentDao.deleteUnverified(studentId);
            throw e;
        }
    }

    public LoginRecord authenticate(String username, String password)
            throws SQLException {
        LoginRecord record = studentDao.findLogin(username);
        if (record == null) {
            return null;
        }
        if (passwordHasher.matches(password, record.passwordHash())) {
            return record;
        }
        if (passwordHasher.matchesLegacySha256(password, record.passwordHash())) {
            if (studentDao.updatePasswordHash(record.id(), record.passwordHash(),
                    passwordHasher.hash(password))) {
                return record;
            }
            // A concurrent login or reset changed the hash. Re-check the current
            // value so an obsolete password cannot establish a session.
            LoginRecord current = studentDao.findLogin(username);
            return current != null
                    && passwordHasher.matches(password, current.passwordHash())
                    ? current : null;
        }
        return null;
    }

    public boolean verify(String email, String token) throws SQLException {
        return studentDao.verifyEmail(email, hashToken(token));
    }

    public void requestPasswordReset(String email)
            throws SQLException, MessagingException {
        String token = generateToken();
        boolean found = studentDao.setResetToken(email, hashToken(token),
            Timestamp.from(Instant.now().plusSeconds(TOKEN_LIFETIME_SECONDS)));
        if (!found) return; // Do not reveal whether the address is registered.
        try {
            mailService.sendPasswordResetCode(email, token);
        } catch (MessagingException e) {
            studentDao.clearResetToken(email);
            throw e;
        }
    }

    public boolean resetPassword(String email, String token, String newPassword)
            throws SQLException {
        validatePassword(newPassword);
        return studentDao.resetPassword(email, hashToken(token),
                passwordHasher.hash(newPassword));
    }

    private String generateToken() {
        byte[] bytes = new byte[24];
        RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    private String hashToken(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return Base64.getEncoder().encodeToString(
                digest.digest(value.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    private void validateRegistration(String username, String password,
                                      String email) {
        if (username == null || username.isBlank() || username.length() > 100) {
            throw new IllegalArgumentException("Username must be 1 to 100 characters.");
        }
        if (email == null || email.isBlank() || email.length() > 255) {
            throw new IllegalArgumentException("A valid-length email is required.");
        }
        validatePassword(password);
    }

    private void validatePassword(String password) {
        if (password == null || password.length() < 8 || password.length() > 128) {
            throw new IllegalArgumentException(
                    "Password must be between 8 and 128 characters.");
        }
    }
}
