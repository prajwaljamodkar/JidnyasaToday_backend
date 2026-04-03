package com.jidnyasatoday.backend.service;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseToken;
import com.jidnyasatoday.backend.dto.AuthResponse;
import com.jidnyasatoday.backend.model.Parent;
import com.jidnyasatoday.backend.model.Staff;
import com.jidnyasatoday.backend.repository.ParentRepository;
import com.jidnyasatoday.backend.repository.StaffRepository;
import com.jidnyasatoday.backend.security.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

/**
 * Handles Firebase ID token verification (one-time at login),
 * parent profile creation/retrieval from PostgreSQL,
 * staff credential validation, and JWT token generation.
 *
 * Flow:
 * 1. Android app does Firebase OTP -> gets Firebase ID token
 * 2. App sends ID token to /api/auth/verify-token
 * 3. This service verifies with Firebase (one-time), creates/gets profile from PostgreSQL
 * 4. Returns a long-lived JWT token (30 days) -> app stores it
 * 5. All subsequent requests use JWT (no more Firebase calls)
 */
@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);
    private final ParentRepository parentRepository;
    private final StaffRepository staffRepository;
    private final JwtUtil jwtUtil;

    public AuthService(ParentRepository parentRepository, StaffRepository staffRepository, JwtUtil jwtUtil) {
        this.parentRepository = parentRepository;
        this.staffRepository = staffRepository;
        this.jwtUtil = jwtUtil;
    }

    /**
     * Verify Firebase ID token and return/create the parent profile from PostgreSQL.
     * Generates a JWT token for persistent login.
     */
    public AuthResponse verifyTokenAndGetUser(String idToken) throws FirebaseAuthException {
        // 1. Verify the Firebase ID token (one-time call to Firebase)
        FirebaseToken decodedToken = FirebaseAuth.getInstance().verifyIdToken(idToken);
        String uid = decodedToken.getUid();
        String phone = decodedToken.getClaims().getOrDefault("phone_number", "").toString();

        log.info("Token verified for uid: {}, phone: {}", uid, phone);

        // 2. Check if the parent profile exists in PostgreSQL
        Optional<Parent> existingParent = parentRepository.findByUid(uid);

        if (existingParent.isPresent()) {
            // Existing user — update last login
            Parent parent = existingParent.get();
            parent.setLastLoginAt(LocalDateTime.now());
            parentRepository.save(parent);

            // Generate JWT
            String jwt = jwtUtil.generateToken(uid, parent.getRole());

            AuthResponse response = new AuthResponse();
            response.setUid(uid);
            response.setPhone(phone);
            response.setProfileComplete(parent.isProfileComplete());
            response.setNewUser(false);
            response.setParentData(parent);
            response.setJwtToken(jwt);
            return response;
        } else {
            // New user — create parent profile in PostgreSQL
            Parent newParent = new Parent();
            newParent.setUid(uid);
            newParent.setPhone(phone);
            newParent.setName("");
            newParent.setEmail("");
            newParent.setAddress("");
            newParent.setSchoolId("");
            newParent.setRole("parent");
            newParent.setProfileComplete(false);
            newParent.setChildren(new ArrayList<>());
            newParent.setFcmToken("");

            parentRepository.save(newParent);

            // Generate JWT
            String jwt = jwtUtil.generateToken(uid, "parent");

            AuthResponse response = new AuthResponse();
            response.setUid(uid);
            response.setPhone(phone);
            response.setProfileComplete(false);
            response.setNewUser(true);
            response.setParentData(null);
            response.setJwtToken(jwt);
            return response;
        }
    }

    /**
     * Validate staff credentials against PostgreSQL.
     * Returns the Staff object with a JWT if valid, null otherwise.
     */
    public Staff validateStaffCredentials(String userId, String password) {
        Optional<Staff> staff = staffRepository.findByUserIdAndPassword(userId, password);
        return staff.orElse(null);
    }

    /**
     * Generate JWT for staff after successful login.
     */
    public String generateStaffToken(Staff staff) {
        return jwtUtil.generateToken(staff.getUserId(), staff.getRole());
    }

    /**
     * Get current user profile (parent) by UID from PostgreSQL.
     */
    public Parent getProfile(String uid) {
        return parentRepository.findByUid(uid).orElse(null);
    }
}
