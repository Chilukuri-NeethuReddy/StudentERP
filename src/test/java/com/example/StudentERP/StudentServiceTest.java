package com.example.StudentERP;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StudentServiceTest {
    @Test
    void testGetCurrentSemAttendance() {
        StudentService service = new StudentService();
        // This checks if the new method returns the correct value
        assertEquals("78% (Running)", service.getCurrentSemAttendance());
    }
}