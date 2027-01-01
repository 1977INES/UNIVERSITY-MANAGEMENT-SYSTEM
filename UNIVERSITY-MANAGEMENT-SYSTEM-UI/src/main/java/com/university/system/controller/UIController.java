package com.university.system.controller;

import java.util.ArrayList;
import java.util.List;

public class UIController {
    private String currentUserRole = "ADMIN";
    private String currentUsername = "admin";

    public boolean authenticate(String username, String password, String selectedRole) {
        if (username == null || username.trim().isEmpty() || password == null || password.isEmpty()) {
            return false;
        }
        // TODO (Integration with Student 2): Call AuthService.login(username, password)
        this.currentUsername = username.trim();
        this.currentUserRole = selectedRole;
        return true;
    }

    public String getCurrentUserRole() {
        return currentUserRole;
    }

    public String getCurrentUsername() {
        return currentUsername;
    }

    public List<Object[]> getSampleStudents() {
        // TODO (Integration): Replace with StudentService.getAllStudents()
        List<Object[]> rows = new ArrayList<>();
        rows.add(new Object[]{"ISJ26001", "Jean-Paul Mbarga", "B.Eng Software Eng.", "Level 2", "jp.mbarga@isj.cm"});
        rows.add(new Object[]{"ISJ26002", "Marie-Claire Ngu", "B.Eng Software Eng.", "Level 2", "mc.ngu@isj.cm"});
        rows.add(new Object[]{"ISJ26003", "Samuel Etoga", "B.Eng Cybersecurity", "Level 3", "s.etoga@isj.cm"});
        return rows;
    }

    public List<Object[]> getSampleCourseOfferings() {
        // TODO (Integration): Replace with RegistrationService.getAvailableOfferings()
        List<Object[]> rows = new ArrayList<>();
        rows.add(new Object[]{"CS201", "Java Programming II", 4, "Engr Tanwi Nkiamboh", "None"});
        rows.add(new Object[]{"CS204", "Database Systems (MySQL)", 4, "Dr. A. Kamga", "CS102"});
        rows.add(new Object[]{"SE202", "Software Engineering & UML", 3, "Engr B. Fouda", "None"});
        rows.add(new Object[]{"MA201", "Discrete Mathematics", 3, "Dr. C. Tchuente", "MA101"});
        return rows;
    }

    public List<Object[]> getSampleMarks() {
        // TODO (Integration): Replace with GradingService.getMarksByOffering()
        List<Object[]> rows = new ArrayList<>();
        rows.add(new Object[]{"ISJ26001", "Jean-Paul Mbarga", 25.0, 56.0, 81.0, "A", 4.0, "DRAFT"});
        rows.add(new Object[]{"ISJ26002", "Marie-Claire Ngu", 22.0, 48.0, 70.0, "B+", 3.5, "DRAFT"});
        rows.add(new Object[]{"ISJ26003", "Samuel Etoga", 18.0, 35.0, 53.0, "C", 2.0, "DRAFT"});
        return rows;
    }

    public List<Object[]> getSampleTimetable() {
        // TODO (Integration): Replace with TimetableService.getWeeklySchedule()
        List<Object[]> rows = new ArrayList<>();
        rows.add(new Object[]{"Monday", "08:00 - 10:00", "CS201", "Java Programming II", "Lab A", "Engr Tanwi"});
        rows.add(new Object[]{"Tuesday", "10:15 - 12:15", "CS204", "Database Systems", "Room 204", "Dr. Kamga"});
        rows.add(new Object[]{"Wednesday", "14:00 - 16:00", "SE202", "Software Eng. & UML", "Room 102", "Engr Fouda"});
        rows.add(new Object[]{"Friday", "08:00 - 10:00", "MA201", "Discrete Mathematics", "Hall B", "Dr. Tchuente"});
        return rows;
    }

    public String generateReportPreview(String reportType) {
        // TODO (Integration): Replace with ReportService.generate(reportType)
        return switch (reportType) {
            case "Official Student Semester Transcript" ->
                    "=== OFFICIAL STUDENT SEMESTER TRANSCRIPT ===\n"
                            + "Student: Jean-Paul Mbarga (ISJ26001) | Programme: B.Eng Software Engineering\n"
                            + "--------------------------------------------------------------------------\n"
                            + "CS201  Java Programming II       | 4 Cr | CA: 25 | Exam: 56 | Total: 81 | A  (4.0)\n"
                            + "CS204  Database Systems (MySQL)  | 4 Cr | CA: 22 | Exam: 50 | Total: 72 | B+ (3.5)\n"
                            + "--------------------------------------------------------------------------\n"
                            + "Semester GPA: 3.75 / 4.00   |   Academic Standing: GOOD STANDING";
            case "Course Enrollment & Attendance Roster" ->
                    "=== COURSE ENROLLMENT & CLASS ATTENDANCE ROSTER ===\n"
                            + "Course: CS201 - Java Programming II | Semester: 2026/2027 Sem 1\n"
                            + "--------------------------------------------------------------------------\n"
                            + "1. ISJ26001 - Jean-Paul Mbarga   [APPROVED]\n"
                            + "2. ISJ26002 - Marie-Claire Ngu   [APPROVED]\n"
                            + "3. ISJ26003 - Samuel Etoga       [APPROVED]\n"
                            + "Total Enrolled: 3 Students";
            case "Exam Results & Pass-Rate Summary" ->
                    "=== COURSE EXAMINATION RESULTS & PASS-RATE SUMMARY ===\n"
                            + "Course: CS201 - Java Programming II\n"
                            + "Class Average: 68.00 | Highest: 81.00 | Lowest: 53.00\n"
                            + "Pass Count: 3 / 3  | Pass Rate: 100.0%";
            case "Weekly Departmental Timetable Report" ->
                    "=== WEEKLY DEPARTMENTAL TIMETABLE REPORT ===\n"
                            + "Mon 08:00-10:00 | CS201 | Lab A    | Engr Tanwi\n"
                            + "Tue 10:15-12:15 | CS204 | Room 204 | Dr. Kamga\n"
                            + "Wed 14:00-16:00 | SE202 | Room 102 | Engr Fouda";
            default ->
                    "=== ACADEMIC STANDING & PROBATION LIST ===\n"
                            + "Threshold: GPA < 2.00\n"
                            + "No students currently on academic probation in selected cohort.";
        };
    }

    public String computeGradeLetter(double total) {
        if (total >= 80) return "A";
        if (total >= 70) return "B+";
        if (total >= 60) return "B";
        if (total >= 55) return "C+";
        if (total >= 50) return "C";
        if (total >= 40) return "D";
        return "F";
    }

    public double computeGradePoint(String letter) {
        return switch (letter) {
            case "A" -> 4.0;
            case "B+" -> 3.5;
            case "B" -> 3.0;
            case "C+" -> 2.5;
            case "C" -> 2.0;
            case "D" -> 1.0;
            default -> 0.0;
        };
    }
}
