package com.collegetracker;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.collegetracker.service.AssignmentService;

@WebServlet("/assignments")
public class AssignmentServlet extends HttpServlet {

    private final AssignmentService assignmentService = new AssignmentService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("studentId") == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED,
                    "Authentication required.");
            return;
        }

        int studentId = (Integer) session.getAttribute("studentId");
        String action = request.getParameter("action");

        try {
            DatabaseSetup.initialize();

            if ("add".equals(action)) {

                int courseId = Integer.parseInt(
                    request.getParameter("courseId"));
                String title = request.getParameter("title");
                String dueDate = request.getParameter("dueDate");

                if (!assignmentService.add(studentId, courseId, title, dueDate)) {
                    response.sendError(403, "Course not found.");
                    return;
                }

            } else if ("edit".equals(action)) {

                int assignmentId = Integer.parseInt(
                    request.getParameter("assignmentId"));
                int courseId = Integer.parseInt(
                    request.getParameter("courseId"));
                String title = request.getParameter("title");
                String dueDate = request.getParameter("dueDate");

                if (!assignmentService.update(studentId, assignmentId, courseId,
                        title, dueDate)) {
                    response.sendError(403, "Assignment or course not found.");
                    return;
                }

            } else if ("complete".equals(action)
                    || "pending".equals(action)) {

                int assignmentId = Integer.parseInt(
                    request.getParameter("assignmentId"));

                if (!assignmentService.setCompleted(studentId, assignmentId,
                        "complete".equals(action))) {
                    response.sendError(403, "Assignment not found.");
                    return;
                }

            } else if ("delete".equals(action)) {

                int assignmentId = Integer.parseInt(
                    request.getParameter("assignmentId"));

                if (!assignmentService.delete(studentId, assignmentId)) {
                    response.sendError(403, "Assignment not found.");
                    return;
                }

            } else {
                response.sendError(400, "Invalid action.");
                return;
            }

            response.sendRedirect("dashboard");

        } catch (IllegalArgumentException e) {
            response.sendError(400, "Invalid assignment information.");
        } catch (SQLException e) {
            throw new ServletException("Database error.", e);
        }
    }

}
