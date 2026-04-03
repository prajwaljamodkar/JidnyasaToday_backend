package com.jidnyasatoday.backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Aggregated dashboard data returned by /api/dashboard/{parentId}.
 * Contains all sections the app displays on the dashboard screen.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardData {
    // Greeting
    private String greeting;
    private String currentDate;

    // Student Info
    private String studentName;
    private String studentInitial;
    private String studentClass;
    private String studentSection;
    private String schoolName;
    private String todayStatusEmoji;
    private String todayStatus;

    // Attendance
    private int totalDays;
    private int presentDays;
    private int absentDays;
    private int attendancePercent;

    // Academic Progress
    private int mathProgress;
    private int languageProgress;
    private int scienceProgress;
    private int artProgress;
    private int motorProgress;

    // Activities
    private List<ActivityItem> todaysActivities;

    // Homework
    private String hw1Title;
    private String hw1Subject;
    private String hw1Status;
    private String hw2Title;
    private String hw2Subject;
    private String hw2Status;
    private String homeworkBadge;

    // Teacher Note
    private String teacherName;
    private String teacherNote;
    private String teacherInitial;
    private String noteTime;
}
