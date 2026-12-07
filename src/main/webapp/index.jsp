<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>College Assignment Tracker</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #eef2f7;
            margin: 0;
            padding: 40px 15px;
        }
        .container {
            max-width: 430px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 4px 15px #0002;
        }
        h1, h2 { text-align: center; }
        h1 { color: #244b8a; font-size: 25px; }
        input {
            width: 100%;
            box-sizing: border-box;
            padding: 12px;
            margin: 8px 0;
            border: 1px solid #ccc;
            border-radius: 6px;
        }
        button {
            width: 100%;
            padding: 12px;
            background: #244b8a;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
        }
        hr { margin: 30px 0; }
        .message { color: green; text-align: center; }
        .error { color: #b00020; text-align: center; }
    </style>
</head>

<body>
<main class="container">
    <h1>College Assignment Tracker</h1>
    <p style="text-align:center">Manage your courses and assignments.</p>

    <c:if test="${param.registered eq 'true'}">
        <p class="message">Registration submitted. Check your email to verify your account.</p>
    </c:if>
    <c:if test="${param.error eq 'login'}">
        <p class="error">Incorrect username or password.</p>
    </c:if>
    <c:if test="${param.error eq 'unverified'}">
        <p class="error">Verify your email before signing in.</p>
    </c:if>
    <c:if test="${param.error eq 'verification'}">
        <p class="error">The verification code is invalid or expired.</p>
    </c:if>
    <c:if test="${param.error eq 'reset'}">
        <p class="error">The password-reset code is invalid or expired.</p>
    </c:if>
    <c:if test="${param.status eq 'verified'}">
        <p class="message">Email verified successfully.</p>
    </c:if>
    <c:if test="${param.status eq 'resetrequested'}">
        <p class="message">If the address is registered, a reset code has been sent.</p>
    </c:if>
    <c:if test="${param.status eq 'reset'}">
        <p class="message">Password updated successfully.</p>
    </c:if>

    <h2>Login</h2>
    <form action="auth" method="post">
        <input type="hidden" name="action" value="login">
        <label for="loginUsername">Username</label>
        <input id="loginUsername" type="text" name="username" maxlength="100" required>
        <label for="loginPassword">Password</label>
        <input id="loginPassword" type="password" name="password" maxlength="128" required>
        <button type="submit">Login</button>
    </form>

    <hr>
    <h2>Create Account</h2>
    <form action="auth" method="post">
        <input type="hidden" name="action" value="register">
        <label for="registerUsername">Username</label>
        <input id="registerUsername" type="text" name="username" maxlength="100" required>
        <label for="registerEmail">Email address</label>
        <input id="registerEmail" type="email" name="email" maxlength="255" required>
        <label for="registerPassword">Password (8–128 characters)</label>
        <input id="registerPassword" type="password" name="password" minlength="8" maxlength="128" required>
        <button type="submit">Register</button>
    </form>

    <hr>
    <h2>Verify Email</h2>
    <form action="auth" method="post">
        <input type="hidden" name="action" value="verify">
        <label for="verifyEmail">Registered email</label>
        <input id="verifyEmail" type="email" name="email" maxlength="255" required>
        <label for="verificationCode">Verification code</label>
        <input id="verificationCode" type="text" name="token" required>
        <button type="submit">Verify Email</button>
    </form>

    <hr>
    <h2>Forgot Password?</h2>
    <form action="auth" method="post">
        <input type="hidden" name="action" value="forgot">
        <label for="forgotEmail">Registered email</label>
        <input id="forgotEmail" type="email" name="email" maxlength="255" required>
        <button type="submit">Request Password Reset</button>
    </form>

    <hr>
    <h2>Reset Password</h2>
    <form action="auth" method="post">
        <input type="hidden" name="action" value="reset">
        <label for="resetEmail">Registered email</label>
        <input id="resetEmail" type="email" name="email" maxlength="255" required>
        <label for="resetCode">Password-reset code</label>
        <input id="resetCode" type="text" name="token" required>
        <label for="newPassword">New password (8–128 characters)</label>
        <input id="newPassword" type="password" name="newPassword" minlength="8" maxlength="128" required>
        <button type="submit">Reset Password</button>
    </form>
</main>
</body>
</html>
