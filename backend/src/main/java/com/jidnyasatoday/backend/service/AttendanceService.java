package com.jidnyasatoday.backend.service;

import com.jidnyasatoday.backend.model.Attendance;
import com.jidnyasatoday.backend.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    /**
     * Get attendance for a student between dates from PostgreSQL.
     */
    public List<Attendance> getAttendance(Long studentId, String startDate, String endDate) {
        if (startDate != null && !startDate.isEmpty() && endDate != null && !endDate.isEmpty()) {
            return attendanceRepository.findByStudentIdAndDateBetweenOrderByDateDesc(studentId, startDate, endDate);
        } else if (startDate != null && !startDate.isEmpty()) {
            return attendanceRepository.findByStudentIdAndDateGreaterThanEqualOrderByDateDesc(studentId, startDate);
        } else if (endDate != null && !endDate.isEmpty()) {
            return attendanceRepository.findByStudentIdAndDateLessThanEqualOrderByDateDesc(studentId, endDate);
        }
        return attendanceRepository.findByStudentIdOrderByDateDesc(studentId);
    }
}
