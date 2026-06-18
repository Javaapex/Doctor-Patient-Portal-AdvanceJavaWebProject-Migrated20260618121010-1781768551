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
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SpecialistTest {

    @Mock
    private Specialist specialist;

    @InjectMocks
    private Specialist specialistInstance;

    @BeforeEach
    void setup() {
        specialistInstance = new Specialist();
    }

    @Test
    void testConstructorWithIdAndName() {
        specialistInstance = new Specialist(1, "John Doe");
        assertEquals(1, specialistInstance.getId());
        assertEquals("John Doe", specialistInstance.getSpecialistName());
    }

    @Test
    void testConstructorWithoutIdAndName() {
        specialistInstance = new Specialist();
        assertEquals(0, specialistInstance.getId());
        assertEquals(null, specialistInstance.getSpecialistName());
    }

    @Test
    void testGetId() {
        specialistInstance = new Specialist(1, "John Doe");
        assertEquals(1, specialistInstance.getId());
    }

    @Test
    void testGetIdWithNullSpecialist() {
        assertThrows(NullPointerException.class, () -> specialistInstance.getId());
    }

    @Test
    void testSetId() {
        specialistInstance = new Specialist(1, "John Doe");
        specialistInstance.setId(2);
        assertEquals(2, specialistInstance.getId());
    }

    @Test
    void testSetIdWithNullSpecialist() {
        assertThrows(NullPointerException.class, () -> specialistInstance.setId(2));
    }

    @Test
    void testGetSpecialistName() {
        specialistInstance = new Specialist(1, "John Doe");
        assertEquals("John Doe", specialistInstance.getSpecialistName());
    }

    @Test
    void testGetSpecialistNameWithNullSpecialist() {
        assertThrows(NullPointerException.class, () -> specialistInstance.getSpecialistName());
    }

    @Test
    void testSetSpecialistName() {
        specialistInstance = new Specialist(1, "John Doe");
        specialistInstance.setSpecialistName("Jane Doe");
        assertEquals("Jane Doe", specialistInstance.getSpecialistName());
    }

    @Test
    void testSetSpecialistNameWithNullSpecialist() {
        assertThrows(NullPointerException.class, () -> specialistInstance.setSpecialistName("Jane Doe"));
    }
}