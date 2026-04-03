package com.jidnyasatoday.backend.service;

import com.jidnyasatoday.backend.model.Fee;
import com.jidnyasatoday.backend.repository.FeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeeService {

    private final FeeRepository feeRepository;

    public FeeService(FeeRepository feeRepository) {
        this.feeRepository = feeRepository;
    }

    /**
     * Get all fees for a student from PostgreSQL.
     */
    public List<Fee> getStudentFees(Long studentId) {
        return feeRepository.findByStudentIdOrderByDueDateDesc(studentId);
    }

    /**
     * Get pending fees for a parent from PostgreSQL.
     */
    public List<Fee> getPendingFees(String parentId) {
        return feeRepository.findByParentIdAndStatus(parentId, "pending");
    }
}
