package com.jidnyasatoday.backend.controller;

import com.jidnyasatoday.backend.dto.ApiResponse;
import com.jidnyasatoday.backend.model.Homework;
import com.jidnyasatoday.backend.service.HomeworkService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/homework")
public class HomeworkController {

    private static final Logger log = LoggerFactory.getLogger(HomeworkController.class);
    private final HomeworkService homeworkService;

    public HomeworkController(HomeworkService homeworkService) {
        this.homeworkService = homeworkService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Homework>>> getHomework(
            @RequestParam String className,
            @RequestParam(required = false) String section) {
        try {
            List<Homework> list = homeworkService.getHomework(className, section);
            return ResponseEntity.ok(ApiResponse.ok(list));
        } catch (Exception e) {
            log.error("Error fetching homework", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to fetch homework"));
        }
    }
}
