package com.jidnyasatoday.backend.controller;

import com.jidnyasatoday.backend.dto.ApiResponse;
import com.jidnyasatoday.backend.dto.ProfileUpdateRequest;
import com.jidnyasatoday.backend.model.Parent;
import com.jidnyasatoday.backend.service.ParentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/parents")
public class ParentController {

    private static final Logger log = LoggerFactory.getLogger(ParentController.class);
    private final ParentService parentService;

    public ParentController(ParentService parentService) {
        this.parentService = parentService;
    }

    @GetMapping("/{uid}")
    public ResponseEntity<ApiResponse<Parent>> getParent(@PathVariable String uid) {
        try {
            Parent parent = parentService.getParent(uid);
            if (parent != null) {
                return ResponseEntity.ok(ApiResponse.ok(parent));
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Parent not found"));
        } catch (Exception e) {
            log.error("Error fetching parent", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to fetch parent profile"));
        }
    }

    @PutMapping("/{uid}/complete-profile")
    public ResponseEntity<ApiResponse<String>> completeProfile(
            @PathVariable String uid,
            @RequestBody ProfileUpdateRequest request) {
        try {
            parentService.completeProfile(uid, request);
            return ResponseEntity.ok(ApiResponse.ok("Profile completed successfully", null));
        } catch (Exception e) {
            log.error("Error completing profile", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to save profile"));
        }
    }
}
