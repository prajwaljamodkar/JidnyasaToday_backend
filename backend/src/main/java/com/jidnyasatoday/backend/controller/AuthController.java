package com.jidnyasatoday.backend.controller;

import com.google.firebase.auth.FirebaseAuthException;
import com.jidnyasatoday.backend.dto.*;
import com.jidnyasatoday.backend.model.Parent;
import com.jidnyasatoday.backend.model.Staff;
import com.jidnyasatoday.backend.service.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * POST /api/auth/verify-token
     * Called by Android app after Firebase OTP login.
     * Verifies ID token with Firebase (one-time), creates/returns parent profile from PostgreSQL,
     * and returns a JWT token for persistent login.
     */
    @PostMapping("/verify-token")
    public ResponseEntity<ApiResponse<AuthResponse>> verifyToken(@RequestBody TokenRequest request) {
        try {
            if (request.getIdToken() == null || request.getIdToken().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error("ID token is required"));
            }

            AuthResponse authResponse = authService.verifyTokenAndGetUser(request.getIdToken());
            return ResponseEntity.ok(ApiResponse.ok("Token verified", authResponse));

        } catch (FirebaseAuthException e) {
            log.error("Firebase auth error", e);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(ApiResponse.error("Invalid or expired token"));
        } catch (Exception e) {
            log.error("Token verification error", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Server error during authentication"));
        }
    }

    /**
     * POST /api/auth/staff-login
     * Validates staff credentials against PostgreSQL.
     * Returns staff data + JWT token for persistent login.
     */
    @PostMapping("/staff-login")
    public ResponseEntity<ApiResponse<Map<String, Object>>> staffLogin(@RequestBody StaffLoginRequest request) {
        try {
            if (request.getUserId() == null || request.getUserId().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error("User ID is required"));
            }
            if (request.getPassword() == null || request.getPassword().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error("Password is required"));
            }

            Staff staff = authService.validateStaffCredentials(
                    request.getUserId(), request.getPassword());

            if (staff != null) {
                String jwt = authService.generateStaffToken(staff);
                Map<String, Object> responseData = Map.of(
                        "staff", staff,
                        "jwtToken", jwt
                );
                return ResponseEntity.ok(ApiResponse.ok("Login successful", responseData));
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(ApiResponse.error("Invalid User ID or Password"));
            }

        } catch (Exception e) {
            log.error("Staff login error", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Login failed. Please try again."));
        }
    }

    /**
     * GET /api/auth/me
     * Get current authenticated user's profile.
     * Requires valid JWT token in Authorization header.
     */
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<Parent>> getMe(Authentication authentication) {
        try {
            String uid = (String) authentication.getPrincipal();
            Parent parent = authService.getProfile(uid);

            if (parent != null) {
                return ResponseEntity.ok(ApiResponse.ok(parent));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.error("Profile not found"));
            }
        } catch (Exception e) {
            log.error("Get profile error", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to fetch profile"));
        }
    }
}
