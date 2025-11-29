package com.example.StudentERP;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StudentServiceTest {
    @Test
    void testGetAttendance() {
        StudentService service = new StudentService();
        assertEquals("85%", service.getAttendance());
    }
}