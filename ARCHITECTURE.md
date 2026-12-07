# Stage 4 MVC architecture

## Request flow

```text
Browser
  -> Servlet controller
     -> Service or Dashboard Facade
        -> DAO
           -> HSQLDB
  <- JSP view receives request attributes through JSTL and Expression Language
```

## Responsibilities

- **Model:** `model.Course`, `model.Assignment`, `model.StudentProfile`, and
  `model.LoginRecord` carry domain and authentication data.
- **View:** `index.jsp` and `WEB-INF/dashboard.jsp` render HTML using JSTL and
  Expression Language. They contain no Java scriptlets or SQL.
- **Controller:** the servlets validate request shape, enforce authentication,
  manage sessions, select HTTP responses, and delegate use cases.
- **Service:** `AuthService`, `CourseService`, `AssignmentService`, and
  `ProfileService` apply validation and business rules. `DashboardFacade`
  coordinates the dashboard use case.
- **DAO:** `StudentDao`, `CourseDao`, and `AssignmentDao` contain all JDBC SQL
  and scope every student-owned mutation by the authenticated student id.

Servlet fields reference stateless service objects. Request-specific and
student-specific values remain local variables or session/request attributes,
so mutable per-user state is not stored in servlet instances.

## Preserved design patterns

- **Facade:** `DashboardFacade` loads the profile, courses, assignments, and
  selected sort result through one use-case boundary.
- **Strategy:** `AssignmentSortingService` selects due-date, title, or
  completion sorting without conditional sorting code in the controller or JSP.

## Password migration

New and reset passwords use bcrypt with cost 12 and a unique generated salt.
Existing Base64 SHA-256 hashes remain usable only for a successful legacy
login. After that successful verification, the DAO replaces the legacy value
with bcrypt using an optimistic `id + previous hash` update. Random email and
reset tokens continue to use SHA-256 only as one-way database lookup values;
they are not passwords and expire after 15 minutes.
