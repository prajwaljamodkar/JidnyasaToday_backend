package com.jidnyasatoday.backend.service;

import com.jidnyasatoday.backend.model.Homework;
import com.jidnyasatoday.backend.repository.HomeworkRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HomeworkService {

    private final HomeworkRepository homeworkRepository;

    public HomeworkService(HomeworkRepository homeworkRepository) {
        this.homeworkRepository = homeworkRepository;
    }

    /**
     * Get homework for a class and optional section from PostgreSQL.
     */
    public List<Homework> getHomework(String className, String section) {
        if (section != null && !section.isEmpty()) {
            return homeworkRepository.findByClassNameAndSectionOrderByDueDateDesc(className, section);
        }
        return homeworkRepository.findByClassNameOrderByDueDateDesc(className);
    }
}
