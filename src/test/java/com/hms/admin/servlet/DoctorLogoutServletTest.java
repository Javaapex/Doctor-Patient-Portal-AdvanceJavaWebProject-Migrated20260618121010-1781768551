package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.admin.model.Doctor;
import com.hms.admin.model.Log;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class DoctorLogoutServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private DoctorLogoutServlet doctorLogoutServlet;

    @BeforeEach
    public void setup() {
        when(request.getSession()).thenReturn(new HttpSession() {
            @Override
            public void removeAttribute(String s) {
            }

            @Override
            public void setAttribute(String s, Object o) {
            }

            @Override
            public Object getAttribute(String s) {
                return null;
            }
        });
    }

    @Test
    public void testDoGet_DoctorLogout() throws ServletException, IOException {
        // Given
        when(request.getSession()).thenReturn(new HttpSession() {
            @Override
            public void removeAttribute(String s) {
            }

            @Override
            public void setAttribute(String s, Object o) {
                if (s.equals("successMsg")) {
                    o = "Doctor Logout Successfully.";
                }
            }

            @Override
            public Object getAttribute(String s) {
                return null;
            }
        });

        // When
        doctorLogoutServlet.doGet(request, response);

        // Then
        verify(request.getSession()).removeAttribute("doctorObj");
        verify(request.getSession()).setAttribute("successMsg", "Doctor Logout Successfully.");
        verify(response).sendRedirect("doctor_login.jsp");
    }

    @Test
    public void testDoGet_NullSession() throws ServletException, IOException {
        // Given
        when(request.getSession()).thenReturn(null);

        // When
        assertThrows(NullPointerException.class, () -> doctorLogoutServlet.doGet(request, response));

        // Then
        // No assertions needed, as the test will fail with a NPE
    }

    @Test
    public void testDoGet_EmptySession() throws ServletException, IOException {
        // Given
        when(request.getSession()).thenReturn(new HttpSession() {
            @Override
            public void removeAttribute(String s) {
            }

            @Override
            public void setAttribute(String s, Object o) {
            }

            @Override
            public Object getAttribute(String s) {
                return null;
            }
        });

        // When
        doctorLogoutServlet.doGet(request, response);

        // Then
        verify(request.getSession()).removeAttribute("doctorObj");
        verify(request.getSession()).setAttribute("successMsg", "Doctor Logout Successfully.");
        verify(response).sendRedirect("doctor_login.jsp");
    }
}