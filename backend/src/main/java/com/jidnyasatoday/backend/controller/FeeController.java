package com.jidnyasatoday.backend.controller;

import com.jidnyasatoday.backend.dto.ApiResponse;
import com.jidnyasatoday.backend.model.Fee;
import com.jidnyasatoday.backend.service.FeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fees")
public class FeeController {

    private static final Logger log = LoggerFactory.getLogger(FeeController.class);
    private final FeeService feeService;

    public FeeController(FeeService feeService) {
        this.feeService = feeService;
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<ApiResponse<List<Fee>>> getStudentFees(@PathVariable Long studentId) {
        try {
            List<Fee> list = feeService.getStudentFees(studentId);
            return ResponseEntity.ok(ApiResponse.ok(list));
        } catch (Exception e) {
            log.error("Error fetching fees", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to fetch fees"));
        }
    }

    @GetMapping("/pending/{parentId}")
    public ResponseEntity<ApiResponse<List<Fee>>> getPendingFees(@PathVariable String parentId) {
        try {
            List<Fee> list = feeService.getPendingFees(parentId);
            return ResponseEntity.ok(ApiResponse.ok(list));
        } catch (Exception e) {
            log.error("Error fetching pending fees", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to fetch pending fees"));
        }
    }
}
