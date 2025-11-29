package com.example.StudentERP;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public String getAttendance() {
        // Code Smell: Unused variable (SonarQube will catch this)
        int temp = 100; 
        return "85%";
    }

    public String getSemMarks() {
        // Code Smell: System.out.println (SonarQube will catch this)
        System.out.println("Calculating Marks...");
        return "Sem 1: 3.5 GPA | Sem 2: 3.8 GPA";
    }
}