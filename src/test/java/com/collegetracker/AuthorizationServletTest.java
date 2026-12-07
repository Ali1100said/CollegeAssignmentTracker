package com.collegetracker;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.Test;

class AuthorizationServletTest {
    @Test
    void dashboardRequiresAuthenticatedSession() throws Exception {
        verifyUnauthorized((request, response) ->
                new DashboardServlet().doGet(request, response));
    }

    @Test
    void courseMutationRequiresAuthenticatedSession() throws Exception {
        verifyUnauthorized((request, response) ->
                new CourseServlet().doPost(request, response));
    }

    @Test
    void assignmentMutationRequiresAuthenticatedSession() throws Exception {
        verifyUnauthorized((request, response) ->
                new AssignmentServlet().doPost(request, response));
    }

    @Test
    void profileMutationRequiresAuthenticatedSession() throws Exception {
        verifyUnauthorized((request, response) ->
                new ProfileServlet().doPost(request, response));
    }

    private void verifyUnauthorized(ServletCall call) throws Exception {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        when(request.getSession(false)).thenReturn(null);

        call.execute(request, response);

        verify(response).sendError(HttpServletResponse.SC_UNAUTHORIZED,
                "Authentication required.");
    }

    @FunctionalInterface
    private interface ServletCall {
        void execute(HttpServletRequest request, HttpServletResponse response)
                throws Exception;
    }
}
