# Stage 4 demonstration guide for Ali

Record the actual application for 1 to 3 minutes in MP4 format with clear
voice-over. Use Chrome and a second browser/profile. Use disposable accounts,
keep passwords off-screen, and show captured emails through a local SMTP tool.

## Preparation checklist

1. Install or open Chrome and a second browser such as Edge.
2. Start Mailpit/MailHog or another local SMTP capture server.
3. Configure the SMTP environment variables from `SMTP_CONFIGURATION.md`.
4. Deploy the final `tracker.war` to Tomcat 9 and open `/tracker/` in both
   browsers.
5. Prepare two unused test emails and two disposable usernames.
6. Confirm screen recording captures the browser, voice, and local email inbox.
7. Hide saved passwords, bookmarks, personal email, notifications, and other
   private information before recording.

## Recording sequence and concise narration

1. **Opening (5 seconds):** “This is the College Assignment Tracker running on
   Tomcat 9 in Chrome and Edge.”
2. **Registration and verification (20 seconds):** Register Account A in Chrome,
   open the captured verification email, and submit its code. Say: “Verification
   is delivered by SMTP and the code expires after 15 minutes.”
3. **Login and profile (15 seconds):** Sign in, update the full name, refresh,
   and briefly show that the value remains. Say: “The profile is stored through
   the service and DAO layers and persists after refresh.”
4. **Course and assignment workflow (35 seconds):** Add and edit a course; add
   an assignment with a due date; edit it; mark it complete; reopen it; show
   due-date, title, and completion sorting. Delete a temporary assignment only
   after its edit/status behavior is visible.
5. **Password recovery (20 seconds):** Request a reset, show the captured reset
   email, submit the code, and log in with the new password. Do not show the
   password while typing.
6. **Two-account isolation (20 seconds):** In Edge, sign into Account B and add
   a different course or assignment. Switch between browsers to show that each
   dashboard contains only its own data. Say: “Student ownership is enforced in
   every DAO query, and cross-account automated tests also pass.”
7. **Logout and close (5 seconds):** Log out from both sessions. Say: “The final
   Maven build has 19 passing automated tests, and Java plus test source files
   are included inside the WAR.”

## Evidence check before submission

- Duration is between 1 and 3 minutes.
- Chrome and another browser are visibly identified.
- Voice-over is audible.
- Registration, verification, login, password recovery, profile persistence,
  course CRUD, assignment CRUD/status/sorting, isolation, and logout are shown.
- No passwords, personal mail, production credentials, or private data appear.
- The finished file is named `Stage4_Demonstration.mp4`.
