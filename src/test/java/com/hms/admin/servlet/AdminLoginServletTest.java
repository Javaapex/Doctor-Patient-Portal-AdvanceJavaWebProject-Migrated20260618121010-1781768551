package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.stubbing.OngoingStubbing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AdminLoginServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private AdminLoginServlet adminLoginServlet;

    @BeforeEach
    void setup() {
        when(request.getParameter("email")).thenReturn("admin@gmail.com");
        when(request.getParameter("password")).thenReturn("admin");
    }

    @Test
    void testValidAdminLogin() throws ServletException, IOException {
        when(request.getSession()).thenReturn(mock(HttpSession.class));
        adminLoginServlet.doPost(request, response);
        verify(response).sendRedirect("admin/index.jsp");
        verify(request.getSession()).setAttribute(anyString(), any(User.class));
    }

    @Test
    void testInvalidAdminLogin() throws ServletException, IOException {
        when(request.getParameter("email")).thenReturn("invalid@gmail.com");
        adminLoginServlet.doPost(request, response);
        verify(response).sendRedirect("admin_login.jsp");
        verify(request.getSession()).setAttribute(anyString(), "Invalid Username or Password.");
    }

    @Test
    void testNullEmail() throws ServletException, IOException {
        when(request.getParameter("email")).thenReturn(null);
        assertThrows(NullPointerException.class, () -> adminLoginServlet.doPost(request, response));
    }

    @Test
    void testNullPassword() throws ServletException, IOException {
        when(request.getParameter("password")).thenReturn(null);
        assertThrows(NullPointerException.class, () -> adminLoginServlet.doPost(request, response));
    }

    @Test
    void testEmptyEmail() throws ServletException, IOException {
        when(request.getParameter("email")).thenReturn("");
        assertThrows(NullPointerException.class, () -> adminLoginServlet.doPost(request, response));
    }

    @Test
    void testEmptyPassword() throws ServletException, IOException {
        when(request.getParameter("password")).thenReturn("");
        assertThrows(NullPointerException.class, () -> adminLoginServlet.doPost(request, response));
    }

    @Test
    void testException() throws ServletException, IOException {
        doThrow(new Exception()).when(request).getParameter(anyString());
        assertThrows(Exception.class, () -> adminLoginServlet.doPost(request, response));
    }
}