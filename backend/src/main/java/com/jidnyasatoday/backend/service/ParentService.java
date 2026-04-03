package com.jidnyasatoday.backend.service;

import com.jidnyasatoday.backend.dto.ProfileUpdateRequest;
import com.jidnyasatoday.backend.model.Parent;
import com.jidnyasatoday.backend.repository.ParentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ParentService {

    private static final Logger log = LoggerFactory.getLogger(ParentService.class);
    private final ParentRepository parentRepository;

    public ParentService(ParentRepository parentRepository) {
        this.parentRepository = parentRepository;
    }

    /**
     * Get parent profile by UID from PostgreSQL.
     */
    public Parent getParent(String uid) {
        return parentRepository.findByUid(uid).orElse(null);
    }

    /**
     * Complete parent profile with all details.
     * Once completed, isProfileComplete = true -> app won't ask again.
     */
    public void completeProfile(String uid, ProfileUpdateRequest request) {
        Optional<Parent> existing = parentRepository.findByUid(uid);
        if (existing.isEmpty()) {
            throw new RuntimeException("Parent not found with uid: " + uid);
        }

        Parent parent = existing.get();
        parent.setName(request.getName());
        parent.setEmail(request.getEmail() != null ? request.getEmail() : "");
        parent.setStudentName(request.getStudentName());
        parent.setDateOfBirth(request.getDob() != null ? request.getDob() : "");
        parent.setStudentClass(request.getStudentClass());
        parent.setSection(request.getSection() != null ? request.getSection() : "");
        parent.setSchoolName(request.getSchoolName() != null ? request.getSchoolName() : "Jidnyasa");
        parent.setSchoolId(request.getSchoolId() != null ? request.getSchoolId() : "");
        parent.setProfileComplete(true);

        parentRepository.save(parent);
        log.info("Profile completed for uid: {}", uid);
    }
}
