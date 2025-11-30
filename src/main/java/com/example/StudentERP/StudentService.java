package com.example.StudentERP;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    // New method for 6-semester marks list
    public String getSemMarksList() {
        // Intentional "Bad Code" for SonarQube
        System.out.println("Fetching 6 semester marks from DB..."); 

        return "<ul class='data-list'>" +
               "<li><span>Sem 1:</span> 8.5 GPA</li>" +
               "<li><span>Sem 2:</span> 7.8 GPA</li>" +
               "<li><span>Sem 3:</span> 8.6 GPA</li>" +
               "<li><span>Sem 4:</span> 7.9 GPA</li>" +
               "<li><span>Sem 5:</span> 7.7 GPA</li>" +
               "<li><span>Sem 6:</span> 9.0 GPA</li>" +
               "</ul>";
    }

    // New method for 6-semester attendance list
    public String getAttendanceHistory() {
        // Intentional "Bad Code" for SonarQube
        int tempVariable = 99; 
        
        return "<ul class='data-list'>" +
               "<li><span>Sem 1:</span> 92%</li>" +
               "<li><span>Sem 2:</span> 88%</li>" +
               "<li><span>Sem 3:</span> 95%</li>" +
               "<li><span>Sem 4:</span> 85%</li>" +
               "<li><span>Sem 5:</span> 90%</li>" +
               "<li><span>Sem 6:</span> 91%</li>" +
               "</ul>";
    }

    // New method for current 7th sem attendance
    public String getCurrentSemAttendance() {
        return "78% (Running)";
    }
}