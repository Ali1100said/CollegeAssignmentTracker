# Tomcat 9 deployment

## Prerequisites

- Java 17
- Apache Maven 3.9 or newer
- Apache Tomcat 9
- HSQLDB is packaged inside the WAR
- An SMTP server or local capture server configured as described in
  `SMTP_CONFIGURATION.md`

## Build and deploy

1. From the repository root, run `mvn clean test`.
2. Run `mvn clean package`.
3. Confirm that `target/tracker.war` exists.
4. Stop Tomcat if it is running.
5. Copy `target/tracker.war` to Tomcat's `webapps` directory.
6. Remove only an old expanded `webapps/tracker` directory when replacing a
   previous deployment. Do not remove the HSQLDB files that hold user data.
7. Configure the database and SMTP environment variables for the account that
   starts Tomcat. Never place secrets in this repository or the WAR.
8. Start Tomcat with `bin/startup.bat` on Windows or `bin/startup.sh` on Unix.
9. Open `http://localhost:8080/tracker/`.

The default development database URL is
`jdbc:hsqldb:file:collegetrackerdb;shutdown=true`. Set `TRACKER_DB_URL`,
`TRACKER_DB_USER`, and `TRACKER_DB_PASSWORD` to use a different HSQLDB location.

## Source-code verification

The Maven WAR configuration intentionally includes production Java sources at
`WEB-INF/source/main/java`, automated test sources at
`WEB-INF/source/test/java`, and deployment documentation at `documentation`.
Inspect them with:

```powershell
jar tf target/tracker.war | Select-String '\.java$|documentation/'
```

The source files are included for course assessment. Tomcat executes the
compiled classes under `WEB-INF/classes`.

## Production notes

- Terminate HTTPS before exposing the application outside a local test machine.
- Set the session cookie `Secure` flag in the production Tomcat context when
  HTTPS is enabled. The application already requests HttpOnly, cookie-only
  sessions and a 30-minute inactivity timeout.
- Back up the HSQLDB files before schema or application upgrades.
- Use a dedicated least-privilege database and SMTP account.
