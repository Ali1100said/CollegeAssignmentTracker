# Stage 4 verification record

Verified on December 7, 2026 against work based on `main` at `8b05d1e`
(merged Stage 3 PR #2).

## Automated tests

- Baseline before Stage 4 changes: 13 tests passed, 0 failures, 0 errors.
- Final `mvn clean test`: 19 tests passed, 0 failures, 0 errors, 0 skipped.
- Final `mvn clean package`: build succeeded and reran the same 19 tests.
- Coverage includes sorting strategies, Dashboard Facade coordination, fresh
  DDL initialization, persistence, CRUD isolation, token expiry, SMTP-delivered
  auth workflows, bcrypt storage, legacy SHA-256 migration, and unauthenticated
  servlet responses.

## WAR inspection

- `target/tracker.war` contains 27 production `.java` files under
  `WEB-INF/source/main/java`.
- It contains 7 automated-test `.java` files under
  `WEB-INF/source/test/java`.
- Compiled classes, JSPs, `web.xml`, HSQLDB, JavaMail, JSTL, bcrypt, DDL, SMTP
  instructions, architecture notes, and deployment instructions are present.
- No production SMTP credential was configured or packaged.

## Tomcat and HTTP verification

- Deployed the packaged WAR on Apache Tomcat 9.0.123 with Java 17.
- Local SMTP capture on port 1025 delivered real verification and reset emails.
- Two disposable accounts completed verification and login in separate HTTP
  sessions.
- Profile update persisted through logout and a later login.
- Course create/edit/list/delete passed.
- Assignment create/edit/list/delete, due date, complete, reopen, and all three
  sorting modes passed.
- Cross-account course edit, assignment add, and assignment update attempts
  returned HTTP 403; the second account's data remained unchanged.
- Logged-out dashboard access returned HTTP 401.
- Password reset rejected the previous password and accepted the replacement.
- The login/registration/recovery page rendered successfully in Microsoft Edge.

## Unverified or manual items

- Google Chrome is not installed on the verification computer, so Chrome and
  the required two-browser demonstration remain unverified.
- The real 1–3 minute MP4 has not been supplied or recorded in this session.
- Production SMTP delivery was not tested; only local SMTP capture was used.
- Elias's student number and every member's individual Stage 4 contribution
  still require team confirmation before the report is submitted.
