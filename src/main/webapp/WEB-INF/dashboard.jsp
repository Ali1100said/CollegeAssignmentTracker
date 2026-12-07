<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>College Assignment Tracker</title>

<style>
    body { font-family: Arial, sans-serif; background: #eef2f7; margin: 0; }
    header { background: #244b8a; color: white; padding: 20px 35px; }
    main {
        max-width: 1000px;
        margin: 30px auto;
        background: white;
        padding: 30px;
        border-radius: 12px;
    }
    h2 { color: #244b8a; }
    input, select {
        padding: 9px;
        margin: 4px;
        border: 1px solid #ccc;
        border-radius: 6px;
    }
    button {
        padding: 9px 15px;
        background: #244b8a;
        color: white;
        border: none;
        border-radius: 6px;
        cursor: pointer;
    }
    .section {
        border: 1px solid #ddd;
        padding: 20px;
        margin-top: 20px;
        border-radius: 8px;
    }
    li { padding: 10px 0; }
    .item {
        margin-bottom: 12px;
        border-bottom: 1px solid #eee;
        padding-bottom: 12px;
    }
    .actions { margin-top: 8px; }
    .actions form { display: inline-block; margin: 3px; }
    .green { background: #27864a; }
    .red { background: #b53d3d; }
    .completed { color: #27864a; font-weight: bold; }
    .pending { color: #ad6511; font-weight: bold; }
    .edit-form {
        display: none;
        margin-top: 10px;
        padding: 10px;
        background: #f3f6fb;
        border-radius: 6px;
    }
    @media (max-width: 700px) {
        main { margin: 0; padding: 18px; border-radius: 0; }
        header { padding: 14px 18px; }
        input, select, button { max-width: 100%; box-sizing: border-box; }
    }
</style>

<script>
    function toggleEdit(id) {
        const element = document.getElementById(id);
        element.style.display = element.style.display === "block" ? "none" : "block";
    }
    function confirmDelete(message) {
        return confirm(message);
    }
</script>
</head>

<body>
<header><h1>College Assignment Tracker</h1></header>

<main>
<h2>Student Dashboard</h2>
<p>Manage your courses and assignments.</p>

<div class="section">
    <h2>My Profile</h2>
    <form action="profile" method="post">
        <label for="fullName">Full name</label>
        <input id="fullName" type="text" name="fullName"
               value="<c:out value="${profile.fullName}"/>"
               maxlength="150" required>
        <label for="email">Email</label>
        <input id="email" type="email" name="email"
               value="<c:out value="${profile.email}"/>"
               maxlength="255" required>
        <button type="submit">Save Profile</button>
    </form>
    <c:if test="${param.profile eq 'updated'}">
        <p class="completed">Profile saved.</p>
    </c:if>
</div>

<div class="section">
    <h2>Add a Course</h2>
    <form action="courses" method="post">
        <input type="hidden" name="action" value="add">
        <label for="courseName">Course name</label>
        <input id="courseName" type="text" name="courseName" maxlength="150" required>
        <button type="submit">Add Course</button>
    </form>
</div>

<div class="section">
<h2>My Courses</h2>
<c:choose>
    <c:when test="${empty courses}"><p>No courses yet.</p></c:when>
    <c:otherwise>
        <ul>
        <c:forEach var="course" items="${courses}">
            <li class="item">
                <strong><c:out value="${course.name}"/></strong>
                <div class="actions">
                    <button type="button" onclick="toggleEdit('course-${course.id}')">Edit</button>
                    <form action="courses" method="post"
                          onsubmit="return confirmDelete('Delete this course and all its assignments?');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="courseId" value="${course.id}">
                        <button type="submit" class="red">Delete</button>
                    </form>
                </div>
                <form id="course-${course.id}" class="edit-form" action="courses" method="post">
                    <input type="hidden" name="action" value="edit">
                    <input type="hidden" name="courseId" value="${course.id}">
                    <label for="courseName-${course.id}">Course name</label>
                    <input id="courseName-${course.id}" type="text" name="courseName"
                           value="<c:out value="${course.name}"/>" maxlength="150" required>
                    <button type="submit" class="green">Save Changes</button>
                </form>
            </li>
        </c:forEach>
        </ul>
    </c:otherwise>
</c:choose>
</div>

<div class="section">
<h2>Add an Assignment</h2>
<form action="assignments" method="post">
    <input type="hidden" name="action" value="add">
    <label for="assignmentCourse">Course</label>
    <select id="assignmentCourse" name="courseId" required>
        <option value="">Select a course</option>
        <c:forEach var="course" items="${courses}">
            <option value="${course.id}"><c:out value="${course.name}"/></option>
        </c:forEach>
    </select>
    <label for="assignmentTitle">Title</label>
    <input id="assignmentTitle" type="text" name="title" maxlength="200" required>
    <label for="assignmentDueDate">Due date</label>
    <input id="assignmentDueDate" type="date" name="dueDate">
    <button type="submit">Add Assignment</button>
</form>
</div>

<div class="section">
<h2>My Assignments</h2>
<form action="dashboard" method="get">
    <label for="sort">Sort assignments by</label>
    <select id="sort" name="sort" onchange="this.form.submit()">
        <c:choose>
            <c:when test="${sortKey eq 'dueDate'}"><option value="dueDate" selected>Due date</option></c:when>
            <c:otherwise><option value="dueDate">Due date</option></c:otherwise>
        </c:choose>
        <c:choose>
            <c:when test="${sortKey eq 'title'}"><option value="title" selected>Title</option></c:when>
            <c:otherwise><option value="title">Title</option></c:otherwise>
        </c:choose>
        <c:choose>
            <c:when test="${sortKey eq 'completion'}"><option value="completion" selected>Completion status</option></c:when>
            <c:otherwise><option value="completion">Completion status</option></c:otherwise>
        </c:choose>
    </select>
    <noscript><button type="submit">Apply Sort</button></noscript>
</form>

<c:choose>
    <c:when test="${empty assignments}"><p>No assignments yet.</p></c:when>
    <c:otherwise>
    <ul>
    <c:forEach var="assignment" items="${assignments}">
        <li class="item">
            <strong><c:out value="${assignment.title}"/></strong>
            — <c:out value="${assignment.courseName}"/>
            — Due:
            <c:choose>
                <c:when test="${empty assignment.dueDate}">No date</c:when>
                <c:otherwise><c:out value="${assignment.dueDate}"/></c:otherwise>
            </c:choose>
            —
            <c:choose>
                <c:when test="${assignment.completed}"><span class="completed">Completed</span></c:when>
                <c:otherwise><span class="pending">Pending</span></c:otherwise>
            </c:choose>

            <div class="actions">
                <form action="assignments" method="post">
                    <c:choose>
                        <c:when test="${assignment.completed}">
                            <input type="hidden" name="action" value="pending">
                            <button type="submit" class="green">Mark Pending</button>
                        </c:when>
                        <c:otherwise>
                            <input type="hidden" name="action" value="complete">
                            <button type="submit" class="green">Mark Complete</button>
                        </c:otherwise>
                    </c:choose>
                    <input type="hidden" name="assignmentId" value="${assignment.id}">
                </form>
                <button type="button" onclick="toggleEdit('assignment-${assignment.id}')">Edit</button>
                <form action="assignments" method="post"
                      onsubmit="return confirmDelete('Delete this assignment?');">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="assignmentId" value="${assignment.id}">
                    <button type="submit" class="red">Delete</button>
                </form>
            </div>

            <form id="assignment-${assignment.id}" class="edit-form" action="assignments" method="post">
                <input type="hidden" name="action" value="edit">
                <input type="hidden" name="assignmentId" value="${assignment.id}">
                <label for="assignmentCourse-${assignment.id}">Course</label>
                <select id="assignmentCourse-${assignment.id}" name="courseId" required>
                    <c:forEach var="course" items="${courses}">
                        <c:choose>
                            <c:when test="${course.id eq assignment.courseId}">
                                <option value="${course.id}" selected><c:out value="${course.name}"/></option>
                            </c:when>
                            <c:otherwise>
                                <option value="${course.id}"><c:out value="${course.name}"/></option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
                <label for="assignmentTitle-${assignment.id}">Title</label>
                <input id="assignmentTitle-${assignment.id}" type="text" name="title"
                       value="<c:out value="${assignment.title}"/>" maxlength="200" required>
                <label for="assignmentDueDate-${assignment.id}">Due date</label>
                <input id="assignmentDueDate-${assignment.id}" type="date" name="dueDate"
                       value="<c:out value="${assignment.dueDate}"/>">
                <button type="submit" class="green">Save Changes</button>
            </form>
        </li>
    </c:forEach>
    </ul>
    </c:otherwise>
</c:choose>
</div>

<form action="auth" method="post">
    <input type="hidden" name="action" value="logout">
    <button type="submit">Logout</button>
</form>
</main>
</body>
</html>
