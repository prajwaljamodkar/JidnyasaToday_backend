package com.jidnyasatoday.backend.repository;

import com.jidnyasatoday.backend.model.Fee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeeRepository extends JpaRepository<Fee, Long> {
    List<Fee> findByStudentIdOrderByDueDateDesc(Long studentId);
    List<Fee> findByParentIdAndStatus(String parentId, String status);
}
