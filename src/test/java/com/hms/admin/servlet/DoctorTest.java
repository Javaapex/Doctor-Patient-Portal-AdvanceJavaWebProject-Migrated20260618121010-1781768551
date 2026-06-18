package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DoctorTest {

    @Mock
    private Doctor doctor;

    @InjectMocks
    private Doctor doctorInstance;

    @BeforeEach
    void setup() {
        doctorInstance = new Doctor();
    }

    @Test
    void testConstructor_NoArgs_ThrowsException() {
        assertThrows(NullPointerException.class, () -> new Doctor());
    }

    @Test
    void testConstructor_AllArgs() {
        String fullName = "John Doe";
        String dateOfBirth = "1990-01-01";
        String qualification = "MD";
        String specialist = "Cardiologist";
        String email = "john.doe@example.com";
        String phone = "1234567890";
        String password = "password123";

        Doctor doctor = new Doctor(fullName, dateOfBirth, qualification, specialist, email, phone, password);
        assertEquals(fullName, doctor.getFullName());
        assertEquals(dateOfBirth, doctor.getDateOfBirth());
        assertEquals(qualification, doctor.getQualification());
        assertEquals(specialist, doctor.getSpecialist());
        assertEquals(email, doctor.getEmail());
        assertEquals(phone, doctor.getPhone());
        assertEquals(password, doctor.getPassword());
    }

    @Test
    void testConstructor_IdArgs() {
        int id = 1;
        String fullName = "John Doe";
        String dateOfBirth = "1990-01-01";
        String qualification = "MD";
        String specialist = "Cardiologist";
        String email = "john.doe@example.com";
        String phone = "1234567890";
        String password = "password123";

        Doctor doctor = new Doctor(id, fullName, dateOfBirth, qualification, specialist, email, phone, password);
        assertEquals(id, doctor.getId());
        assertEquals(fullName, doctor.getFullName());
        assertEquals(dateOfBirth, doctor.getDateOfBirth());
        assertEquals(qualification, doctor.getQualification());
        assertEquals(specialist, doctor.getSpecialist());
        assertEquals(email, doctor.getEmail());
        assertEquals(phone, doctor.getPhone());
        assertEquals(password, doctor.getPassword());
    }

    @Test
    void testGetId() {
        int id = 1;
        doctorInstance.setId(id);
        assertEquals(id, doctorInstance.getId());
    }

    @Test
    void testSetId() {
        int id = 1;
        doctorInstance.setId(id);
        assertEquals(id, doctorInstance.getId());
    }

    @Test
    void testGetFullName() {
        String fullName = "John Doe";
        doctorInstance.setFullName(fullName);
        assertEquals(fullName, doctorInstance.getFullName());
    }

    @Test
    void testSetFullName() {
        String fullName = "John Doe";
        doctorInstance.setFullName(fullName);
        assertEquals(fullName, doctorInstance.getFullName());
    }

    @Test
    void testGetDateOfBirth() {
        String dateOfBirth = "1990-01-01";
        doctorInstance.setDateOfBirth(dateOfBirth);
        assertEquals(dateOfBirth, doctorInstance.getDateOfBirth());
    }

    @Test
    void testSetDateOfBirth() {
        String dateOfBirth = "1990-01-01";
        doctorInstance.setDateOfBirth(dateOfBirth);
        assertEquals(dateOfBirth, doctorInstance.getDateOfBirth());
    }

    @Test
    void testGetQualification() {
        String qualification = "MD";
        doctorInstance.setQualification(qualification);
        assertEquals(qualification, doctorInstance.getQualification());
    }

    @Test
    void testSetQualification() {
        String qualification = "MD";
        doctorInstance.setQualification(qualification);
        assertEquals(qualification, doctorInstance.getQualification());
    }

    @Test
    void testGetSpecialist() {
        String specialist = "Cardiologist";
        doctorInstance.setSpecialist(specialist);
        assertEquals(specialist, doctorInstance.getSpecialist());
    }

    @Test
    void testSetSpecialist() {
        String specialist = "Cardiologist";
        doctorInstance.setSpecialist(specialist);
        assertEquals(specialist, doctorInstance.getSpecialist());
    }

    @Test
    void testGetEmail() {
        String email = "john.doe@example.com";
        doctorInstance.setEmail(email);
        assertEquals(email, doctorInstance.getEmail());
    }

    @Test
    void testSetEmail() {
        String email = "john.doe@example.com";
        doctorInstance.setEmail(email);
        assertEquals(email, doctorInstance.getEmail());
    }

    @Test
    void testGetPhone() {
        String phone = "1234567890";
        doctorInstance.setPhone(phone);
        assertEquals(phone, doctorInstance.getPhone());
    }

    @Test
    void testSetPhone() {
        String phone = "1234567890";
        doctorInstance.setPhone(phone);
        assertEquals(phone, doctorInstance.getPhone());
    }

    @Test
    void testGetPassword() {
        String password = "password123";
        doctorInstance.setPassword(password);
        assertEquals(password, doctorInstance.getPassword());
    }

    @Test
    void testSetPassword() {
        String password = "password123";
        doctorInstance.setPassword(password);
        assertEquals(password, doctorInstance.getPassword());
    }
}