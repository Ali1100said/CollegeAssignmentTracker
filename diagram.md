# College Assignment Tracker — UML Class Diagram

```mermaid
classDiagram
    class Course {
        +int id
        +String name
    }

    class Assignment {
        +int id
        +int courseId
        +String title
        +Date dueDate
        +boolean completed
    }

    class DashboardFacade {
        +loadDashboard(studentId, sortKey) DashboardData
    }

    class AssignmentSortStrategy {
        <<interface>>
        +key() String
        +sort(assignments) List
    }

    class DueDateSortStrategy
    class TitleSortStrategy
    class CompletionSortStrategy

    Course "1" --> "0..*" Assignment : contains
    DashboardFacade --> StudentProfile : loads profile
    DashboardFacade --> Course : loads courses
    DashboardFacade --> Assignment : loads assignments
    DashboardFacade --> AssignmentSortStrategy : selects
    AssignmentSortStrategy <|.. DueDateSortStrategy
    AssignmentSortStrategy <|.. TitleSortStrategy
    AssignmentSortStrategy <|.. CompletionSortStrategy
    AuthService --> PasswordHasher : hashes and migrates
    CourseService --> CourseDao
    AssignmentService --> AssignmentDao
    ProfileService --> StudentDao
```
