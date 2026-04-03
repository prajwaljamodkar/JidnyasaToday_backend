package com.jidnyasatoday.backend.service;

import com.jidnyasatoday.backend.model.*;
import com.jidnyasatoday.backend.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Aggregates data from multiple PostgreSQL tables into a single
 * DashboardData response. Replaces old Firestore-based approach.
 */
@Service
public class DashboardService {

    private static final Logger log = LoggerFactory.getLogger(DashboardService.class);
    private final ParentRepository parentRepository;
    private final StudentRepository studentRepository;
    private final AttendanceRepository attendanceRepository;
    private final ActivityRepository activityRepository;
    private final HomeworkRepository homeworkRepository;
    private final TeacherNoteRepository teacherNoteRepository;

    public DashboardService(ParentRepository parentRepository,
                            StudentRepository studentRepository,
                            AttendanceRepository attendanceRepository,
                            ActivityRepository activityRepository,
                            HomeworkRepository homeworkRepository,
                            TeacherNoteRepository teacherNoteRepository) {
        this.parentRepository = parentRepository;
        this.studentRepository = studentRepository;
        this.attendanceRepository = attendanceRepository;
        this.activityRepository = activityRepository;
        this.homeworkRepository = homeworkRepository;
        this.teacherNoteRepository = teacherNoteRepository;
    }

    /**
     * Build full dashboard data for a parent.
     */
    public DashboardData getDashboard(String parentUid) {
        DashboardData data = new DashboardData();

        // 1. Get parent profile from PostgreSQL
        Optional<Parent> parentOpt = parentRepository.findByUid(parentUid);
        if (parentOpt.isEmpty()) {
            return data;
        }

        Parent parent = parentOpt.get();
        String parentName = parent.getName();
        String studentName = parent.getStudentName();
        String studentClass = parent.getStudentClass();
        String section = parent.getSection();
        String schoolName = parent.getSchoolName();

        // Greeting
        data.setGreeting(buildGreeting(parentName));
        data.setCurrentDate(new SimpleDateFormat("EEEE, dd MMM yyyy", Locale.getDefault()).format(new Date()));

        // Student Info
        data.setStudentName(studentName != null && !studentName.isEmpty() ? studentName : "Student");
        data.setStudentInitial(studentName != null && !studentName.isEmpty()
                ? String.valueOf(studentName.charAt(0)).toUpperCase() : "S");
        if (studentClass != null && !studentClass.isEmpty()) {
            data.setStudentClass(section != null && !section.isEmpty()
                    ? studentClass + " • " + section : studentClass);
        } else {
            data.setStudentClass("Class not set");
        }
        data.setSchoolName(schoolName != null && !schoolName.isEmpty() ? schoolName : "School not set");

        // 2. Attendance
        loadAttendance(data, parentUid, studentClass);

        // 3. Academic progress
        loadAcademicProgress(data);

        // 4. Today's activities
        loadActivities(data, studentClass);

        // 5. Homework
        loadHomework(data, studentClass, section);

        // 6. Teacher note
        loadTeacherNote(data, parentUid);

        return data;
    }

    private String buildGreeting(String parentName) {
        int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
        String greeting;
        if (hour < 12) greeting = "Good morning";
        else if (hour < 17) greeting = "Good afternoon";
        else greeting = "Good evening";

        if (parentName != null && !parentName.isEmpty()) {
            String firstName = parentName.split(" ")[0];
            return greeting + ", " + firstName + " 👋";
        }
        return greeting + " 👋";
    }

    private void loadAttendance(DashboardData data, String parentUid, String studentClass) {
        try {
            // Find students linked to this parent
            List<Student> students = studentRepository.findByParentId(parentUid);

            if (!students.isEmpty()) {
                Long studentId = students.get(0).getId();

                List<Attendance> attendanceList = attendanceRepository.findByStudentId(studentId);

                int total = attendanceList.size();
                int present = 0;
                String todayStatus = "Unknown";
                String todayStr = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

                for (Attendance att : attendanceList) {
                    if ("present".equalsIgnoreCase(att.getStatus())) present++;
                    if (todayStr.equals(att.getDate())) {
                        todayStatus = att.getStatus() != null ? att.getStatus() : "Unknown";
                    }
                }

                if (total > 0) {
                    data.setTotalDays(total);
                    data.setPresentDays(present);
                    data.setAbsentDays(total - present);
                    data.setAttendancePercent((present * 100) / total);
                    data.setTodayStatus(todayStatus);
                    data.setTodayStatusEmoji("present".equalsIgnoreCase(todayStatus) ? "✅" : "❌");
                    return;
                }
            }
        } catch (Exception e) {
            log.warn("Could not load attendance, using defaults", e);
        }

        // Defaults
        data.setTotalDays(25);
        data.setPresentDays(23);
        data.setAbsentDays(2);
        data.setAttendancePercent(92);
        data.setTodayStatusEmoji("✅");
        data.setTodayStatus("Present");
    }

    private void loadAcademicProgress(DashboardData data) {
        // TODO: Replace with real data from PostgreSQL "progress" table
        data.setMathProgress(85);
        data.setLanguageProgress(78);
        data.setScienceProgress(90);
        data.setArtProgress(95);
        data.setMotorProgress(82);
    }

    private void loadActivities(DashboardData data, String studentClass) {
        try {
            List<Activity> activities = activityRepository.findTop4ByClassNameOrderByCreatedAtDesc(studentClass);

            if (!activities.isEmpty()) {
                List<ActivityItem> items = new ArrayList<>();
                for (Activity act : activities) {
                    items.add(new ActivityItem(act.getCategory(), act.getTitle(), act.getCategoryColor()));
                }
                data.setTodaysActivities(items);
                return;
            }
        } catch (Exception e) {
            log.warn("Could not load activities, using defaults", e);
        }

        // Defaults
        List<ActivityItem> defaults = new ArrayList<>();
        defaults.add(new ActivityItem("Art", "Clay Modeling Basics", "#F39C12"));
        defaults.add(new ActivityItem("Motor Skills", "Finger Painting Session", "#27AE60"));
        defaults.add(new ActivityItem("Music", "Nursery Rhymes Sing-along", "#8E44AD"));
        defaults.add(new ActivityItem("Language", "Story Time — Three Bears", "#4B91E2"));
        data.setTodaysActivities(defaults);
    }

    private void loadHomework(DashboardData data, String className, String section) {
        try {
            List<Homework> hwList;
            if (section != null && !section.isEmpty()) {
                hwList = homeworkRepository.findByClassNameAndSectionOrderByDueDateDesc(className, section);
            } else {
                hwList = homeworkRepository.findByClassNameOrderByDueDateDesc(className);
            }

            if (!hwList.isEmpty()) {
                if (hwList.size() > 0) {
                    Homework hw1 = hwList.get(0);
                    data.setHw1Title(hw1.getTitle());
                    data.setHw1Subject(hw1.getSubject() + " • Due " + hw1.getDueDate());
                    data.setHw1Status("Pending");
                }
                if (hwList.size() > 1) {
                    Homework hw2 = hwList.get(1);
                    data.setHw2Title(hw2.getTitle());
                    data.setHw2Subject(hw2.getSubject() + " • Due " + hw2.getDueDate());
                    data.setHw2Status("Done ✓");
                }
                data.setHomeworkBadge(hwList.size() + " items");
                return;
            }
        } catch (Exception e) {
            log.warn("Could not load homework, using defaults", e);
        }

        // Defaults
        data.setHw1Title("Learn alphabets A-E");
        data.setHw1Subject("Language • Due Tomorrow");
        data.setHw1Status("Pending");
        data.setHw2Title("Count objects 1-10");
        data.setHw2Subject("Math • Due Today");
        data.setHw2Status("Done ✓");
        data.setHomeworkBadge("1 pending");
    }

    private void loadTeacherNote(DashboardData data, String parentUid) {
        try {
            List<TeacherNote> notes = teacherNoteRepository.findByParentIdOrderByCreatedAtDesc(parentUid);

            if (!notes.isEmpty()) {
                TeacherNote note = notes.get(0);
                String teacherName = note.getTeacherName();
                data.setTeacherName(teacherName != null ? teacherName : "Teacher");
                data.setTeacherNote(note.getNoteText());
                data.setTeacherInitial(teacherName != null ? String.valueOf(teacherName.charAt(0)) : "T");
                data.setNoteTime(note.getTime());
                return;
            }
        } catch (Exception e) {
            log.warn("Could not load teacher notes, using defaults", e);
        }

        // Defaults
        data.setTeacherName("Ms. Sarah");
        data.setTeacherNote("Your child was very helpful during cleanup time today! " +
                "Showed great teamwork and leadership.");
        data.setTeacherInitial("M");
        data.setNoteTime("Today, " + new SimpleDateFormat("h:mm a", Locale.getDefault()).format(new Date()));
    }
}
