package com.jidnyasatoday.backend.controller;

import com.jidnyasatoday.backend.dto.ApiResponse;
import com.jidnyasatoday.backend.model.DashboardData;
import com.jidnyasatoday.backend.service.DashboardService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private static final Logger log = LoggerFactory.getLogger(DashboardController.class);
    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    /**
     * GET /api/dashboard/{parentId}
     * Returns aggregated dashboard data for the parent's child.
     */
    @GetMapping("/{parentId}")
    public ResponseEntity<ApiResponse<DashboardData>> getDashboard(@PathVariable String parentId) {
        try {
            DashboardData data = dashboardService.getDashboard(parentId);
            return ResponseEntity.ok(ApiResponse.ok(data));
        } catch (Exception e) {
            log.error("Error loading dashboard", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to load dashboard"));
        }
    }
}
