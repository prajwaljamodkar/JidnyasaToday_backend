package com.jidnyasatoday.backend.service;

import com.jidnyasatoday.backend.model.Progress;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProgressService {

    public List<Progress> getByStudent(Long studentId) {
        return List.of(
                new Progress(1L, studentId, "Reading", 80, "Good"),
                new Progress(2L, studentId, "Writing", 70, "Needs Improvement")
        );
    }
}