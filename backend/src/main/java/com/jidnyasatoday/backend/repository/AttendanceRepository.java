package com.jidnyasatoday.backend.repository;

import com.jidnyasatoday.backend.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByStudentId(Long studentId);
    List<Attendance> findByStudentIdOrderByDateDesc(Long studentId);
    List<Attendance> findByStudentIdAndDateBetweenOrderByDateDesc(Long studentId, String startDate, String endDate);
    List<Attendance> findByStudentIdAndDateGreaterThanEqualOrderByDateDesc(Long studentId, String startDate);
    List<Attendance> findByStudentIdAndDateLessThanEqualOrderByDateDesc(Long studentId, String endDate);
}
