package com.jidnyasatoday.backend.controller;

import com.jidnyasatoday.backend.dto.ApiResponse;
import com.jidnyasatoday.backend.model.Student;
import com.jidnyasatoday.backend.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private static final Logger log = LoggerFactory.getLogger(StudentController.class);
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getChildren(@RequestParam String parentId) {
        try {
            List<Student> children = studentService.getChildrenByParent(parentId);
            return ResponseEntity.ok(ApiResponse.ok(children));
        } catch (Exception e) {
            log.error("Error fetching children", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to fetch children"));
        }
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<ApiResponse<Student>> getStudent(@PathVariable Long studentId) {
        try {
            Student student = studentService.getStudent(studentId);
            if (student != null) {
                return ResponseEntity.ok(ApiResponse.ok(student));
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Student not found"));
        } catch (Exception e) {
            log.error("Error fetching student", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to fetch student"));
        }
    }
}
