package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.Appointment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AppointmentDAOTest {

    @Mock
    private Connection conn;

    @Mock
    private PreparedStatement pstmt;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private AppointmentDAO appointmentDAO;

    @BeforeEach
    public void setup() {
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(true).thenReturn(false);
        when(resultSet.getInt(anyInt())).thenReturn(1);
        when(resultSet.getString(anyInt())).thenReturn("test");
    }

    @Test
    public void testAddAppointment() {
        Appointment appointment = new Appointment();
        appointment.setUserId(1);
        appointment.setFullName("test");
        appointment.setGender("test");
        appointment.setAge("test");
        appointment.setAppointmentDate("test");
        appointment.setEmail("test");
        appointment.setPhone("test");
        appointment.setDiseases("test");
        appointment.setDoctorId(1);
        appointment.setAddress("test");
        appointment.setStatus("test");

        boolean result = appointmentDAO.addAppointment(appointment);
        assertEquals(true, result);
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    public void testAddAppointmentNull() {
        Appointment appointment = null;
        boolean result = appointmentDAO.addAppointment(appointment);
        assertEquals(false, result);
        verify(pstmt, never()).executeUpdate();
    }

    @Test
    public void testAddAppointmentException() {
        doThrow(new Exception()).when(pstmt).executeUpdate();
        Appointment appointment = new Appointment();
        appointment.setUserId(1);
        appointment.setFullName("test");
        appointment.setGender("test");
        appointment.setAge("test");
        appointment.setAppointmentDate("test");
        appointment.setEmail("test");
        appointment.setPhone("test");
        appointment.setDiseases("test");
        appointment.setDoctorId(1);
        appointment.setAddress("test");
        appointment.setStatus("test");

        boolean result = appointmentDAO.addAppointment(appointment);
        assertEquals(false, result);
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    public void testGetAllAppointmentByLoginUser() {
        List<Appointment> appList = appointmentDAO.getAllAppointmentByLoginUser(1);
        assertEquals(1, appList.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testGetAllAppointmentByLoginUserEmpty() {
        when(resultSet.next()).thenReturn(false);
        List<Appointment> appList = appointmentDAO.getAllAppointmentByLoginUser(1);
        assertEquals(0, appList.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testGetAllAppointmentByLoginUserException() {
        doThrow(new Exception()).when(pstmt).executeQuery();
        List<Appointment> appList = appointmentDAO.getAllAppointmentByLoginUser(1);
        assertEquals(0, appList.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testGetAllAppointmentByLoginDoctor() {
        List<Appointment> appList = appointmentDAO.getAllAppointmentByLoginDoctor(1);
        assertEquals(1, appList.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testGetAllAppointmentByLoginDoctorEmpty() {
        when(resultSet.next()).thenReturn(false);
        List<Appointment> appList = appointmentDAO.getAllAppointmentByLoginDoctor(1);
        assertEquals(0, appList.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testGetAllAppointmentByLoginDoctorException() {
        doThrow(new Exception()).when(pstmt).executeQuery();
        List<Appointment> appList = appointmentDAO.getAllAppointmentByLoginDoctor(1);
        assertEquals(0, appList.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testGetAppointmentById() {
        Appointment appointment = appointmentDAO.getAppointmentById(1);
        assertNotNull(appointment);
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testGetAppointmentByIdNull() {
        when(resultSet.next()).thenReturn(false);
        Appointment appointment = appointmentDAO.getAppointmentById(1);
        assertNull(appointment);
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testGetAppointmentByIdException() {
        doThrow(new Exception()).when(pstmt).executeQuery();
        Appointment appointment = appointmentDAO.getAppointmentById(1);
        assertNull(appointment);
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testUpdateDrAppointmentCommentStatus() {
        boolean result = appointmentDAO.updateDrAppointmentCommentStatus(1, 1, "test");
        assertEquals(true, result);
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    public void testUpdateDrAppointmentCommentStatusNull() {
        boolean result = appointmentDAO.updateDrAppointmentCommentStatus(1, 1, null);
        assertEquals(false, result);
        verify(pstmt, never()).executeUpdate();
    }

    @Test
    public void testUpdateDrAppointmentCommentStatusException() {
        doThrow(new Exception()).when(pstmt).executeUpdate();
        boolean result = appointmentDAO.updateDrAppointmentCommentStatus(1, 1, "test");
        assertEquals(false, result);
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    public void testGetAllAppointment() {
        List<Appointment> appList = appointmentDAO.getAllAppointment();
        assertEquals(1, appList.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testGetAllAppointmentEmpty() {
        when(resultSet.next()).thenReturn(false);
        List<Appointment> appList = appointmentDAO.getAllAppointment();
        assertEquals(0, appList.size());
        verify(pstmt, times(1)).executeQuery();
    }

    @Test
    public void testGetAllAppointmentException() {
        doThrow(new Exception()).when(pstmt).executeQuery();
        List<Appointment> appList = appointmentDAO.getAllAppointment();
        assertEquals(0, appList.size());
        verify(pstmt, times(1)).executeQuery();
    }
}