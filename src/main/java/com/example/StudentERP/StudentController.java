package com.example.StudentERP;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/")
    public String home() {
        return "<h1 style='color:blue'>Student ERP System</h1>" + 
               "<h3>Student ID: 501</h3>" +
               "<p><b>Attendance:</b> " + studentService.getAttendance() + "</p>" +
               "<p><b>Marks:</b> " + studentService.getSemMarks() + "</p>";
    }
}