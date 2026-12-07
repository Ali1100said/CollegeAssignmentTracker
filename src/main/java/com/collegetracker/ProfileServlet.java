
package com.collegetracker;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.collegetracker.service.ProfileService;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    private final ProfileService profileService = new ProfileService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("studentId") == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED,
                    "Authentication required.");
            return;
        }

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");

        int studentId = (Integer) session.getAttribute("studentId");

        try {
            DatabaseSetup.initialize();

            boolean updated = profileService.update(studentId, fullName, email);
            if (!updated) {
                response.sendError(404, "Profile not found.");
                return;
            }

            response.sendRedirect("dashboard?profile=updated");

        } catch (IllegalArgumentException e) {
            response.sendError(400, e.getMessage());
        } catch (SQLException e) {
            throw new ServletException("Unable to update profile.", e);
        }
    }
}
