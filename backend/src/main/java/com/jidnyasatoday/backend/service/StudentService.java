package com.jidnyasatoday.backend.service;

import com.jidnyasatoday.backend.model.Student;
import com.jidnyasatoday.backend.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Get all children of a parent from PostgreSQL.
     */
    public List<Student> getChildrenByParent(String parentId) {
        return studentRepository.findByParentIdOrderByNameAsc(parentId);
    }

    /**
     * Get a single student by ID from PostgreSQL.
     */
    public Student getStudent(Long studentId) {
        Optional<Student> student = studentRepository.findById(studentId);
        return student.orElse(null);
    }
}
