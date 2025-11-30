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
        return "<!DOCTYPE html>" +
               "<html>" +
               "<head>" +
               "<title>Student ERP Dashboard</title>" +
               "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
               "<style>" +
               "body { font-family: 'Segoe UI', sans-serif; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); display: flex; justify-content: center; align-items: center; min-height: 100vh; margin: 0; padding: 20px; box-sizing: border-box; }" +
               
               // Card Styling - MADE BIGGER (WIDER)
               ".card { background: rgba(255, 255, 255, 0.98); padding: 40px; border-radius: 20px; box-shadow: 0 20px 50px rgba(0,0,0,0.3); text-align: center; width: 100%; max-width: 700px; }" +
               
               // Header
               "h1 { color: #2d3748; margin-top: 0; font-size: 2.5em; }" +
               ".subtitle { color: #718096; margin-bottom: 40px; font-size: 16px; text-transform: uppercase; letter-spacing: 1.5px; }" +
               
               // Buttons - UPDATED FOR 3 COLUMNS
               ".btn-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 15px; margin-bottom: 20px; }" +
               ".btn-card { background: white; padding: 20px 10px; border-radius: 12px; border: 2px solid #e2e8f0; cursor: pointer; transition: all 0.2s; display: flex; flex-direction: column; align-items: center; justify-content: center; }" +
               ".btn-card:hover { border-color: #667eea; transform: translateY(-5px); box-shadow: 0 10px 20px rgba(102, 126, 234, 0.2); }" +
               ".icon { font-size: 35px; margin-bottom: 10px; display: block; }" +
               ".btn-label { font-weight: 700; color: #4a5568; font-size: 14px; }" +
               
               // Data Views
               ".view-section { display: none; text-align: left; animation: fadeIn 0.3s; }" +
               ".back-btn { background: #e2e8f0; border: none; padding: 8px 15px; border-radius: 5px; cursor: pointer; color: #4a5568; font-weight: bold; margin-bottom: 20px; }" +
               ".back-btn:hover { background: #cbd5e0; }" +
               "h2 { color: #2d3748; border-bottom: 2px solid #e2e8f0; padding-bottom: 10px; }" +
               
               // NEW STYLES FOR THE LISTS
               ".data-list { list-style-type: none; padding: 0; }" +
               ".data-list li { background: #f7fafc; border: 1px solid #edf2f7; padding: 15px; margin-bottom: 10px; border-radius: 8px; display: flex; justify-content: space-between; font-weight: bold; color: #2d3748; }" +
               ".data-list li span { color: #718096; font-weight: normal; }" +
               ".big-data { font-size: 40px; font-weight: 800; color: #667eea; text-align: center; margin: 30px 0; }" +

               "@keyframes fadeIn { from { opacity: 0; transform: translateY(20px); } to { opacity: 1; transform: translateY(0); } }" +
               "</style>" +
               
               "<script>" +
               "function showSection(id) {" +
               "   document.getElementById('dashboard').style.display = 'none';" +
               "   document.getElementById(id).style.display = 'block';" +
               "}" +
               "function goBack() {" +
               // Hide all possible views
               "   document.getElementById('attendance-view').style.display = 'none';" +
               "   document.getElementById('marks-view').style.display = 'none';" +
               "   document.getElementById('sem7-view').style.display = 'none';" +
               // Show dashboard
               "   document.getElementById('dashboard').style.display = 'block';" +
               "}" +
               "</script>" +
               "</head>" +
               "<body>" +
               
               "<div class='card'>" +
               
                   // --- MAIN DASHBOARD ---
                   "<div id='dashboard'>" +
                       "<h1>🎓 Student ERP</h1>" +
                       "<p class='subtitle'>Welcome, Neethu (ID: 501) • Final Year</p>" +
                       
                       "<div class='btn-grid'>" +
                           // Button 1
                           "<div class='btn-card' onclick=\"showSection('attendance-view')\">" +
                               "<span class='icon'>📅</span>" +
                               "<span class='btn-label'>History (Sem 1-6)</span>" +
                           "</div>" +
                            // Button 2
                           "<div class='btn-card' onclick=\"showSection('marks-view')\">" +
                               "<span class='icon'>📊</span>" +
                               "<span class='btn-label'>Marks (Sem 1-6)</span>" +
                           "</div>" +
                            // Button 3 (NEW)
                           "<div class='btn-card' style='border-color: #667eea; background: #f0f4ff;' onclick=\"showSection('sem7-view')\">" +
                               "<span class='icon'>🚀</span>" +
                               "<span class='btn-label'>Current Sem 7</span>" +
                           "</div>" +
                       "</div>" +
                       "<p style='font-size: 14px; color: #a0aec0; margin-top: 30px;'>DevOps Pipeline Verified ✅</p>" +
                   "</div>" +

                   // --- VIEW 1: ATTENDANCE HISTORY (LIST) ---
                   "<div id='attendance-view' class='view-section'>" +
                       "<button class='back-btn' onclick='goBack()'>← Back to Dashboard</button>" +
                       "<h2>📅 Attendance History (Sem 1-6)</h2>" +
                       // Inserting the list from the service
                       studentService.getAttendanceHistory() +
                   "</div>" +

                   // --- VIEW 2: MARKS HISTORY (LIST) ---
                   "<div id='marks-view' class='view-section'>" +
                       "<button class='back-btn' onclick='goBack()'>← Back to Dashboard</button>" +
                       "<h2>📊 Semester Marks (Sem 1-6)</h2>" +
                       // Inserting the list from the service
                       studentService.getSemMarksList() +
                   "</div>" +

                   // --- VIEW 3: CURRENT SEM 7 (NEW) ---
                   "<div id='sem7-view' class='view-section'>" +
                       "<button class='back-btn' onclick='goBack()'>← Back to Dashboard</button>" +
                       "<h2>🚀 Current Semester 7 Status</h2>" +
                       "<p style='text-align:center; font-size: 18px; color: #718096;'>Live Attendance Tracking:</p>" +
                       "<div class='big-data'>" + studentService.getCurrentSemAttendance() + "</div>" +
                       "<p style='text-align: center; color: #48bb78; font-weight: bold;'>You are on track! Keep it up.</p>" +
                   "</div>" +

               "</div>" +
               "</body>" +
               "</html>";
    }
}