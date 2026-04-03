package com.jidnyasatoday.backend.service;

import com.jidnyasatoday.backend.model.Announcement;
import com.jidnyasatoday.backend.repository.AnnouncementRepository;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class AnnouncementService {

    private final AnnouncementRepository announcementRepository;

    public AnnouncementService(AnnouncementRepository announcementRepository) {
        this.announcementRepository = announcementRepository;
    }

    /**
     * Get announcements for a school (for all or specific class) from PostgreSQL.
     */
    public List<Announcement> getAnnouncements(String schoolId, String targetClass) {
        if (targetClass != null && !targetClass.isEmpty()) {
            return announcementRepository.findBySchoolIdAndTargetClassInOrderByCreatedAtDesc(
                    schoolId, Arrays.asList("all", targetClass));
        }
        return announcementRepository.findBySchoolIdOrderByCreatedAtDesc(schoolId);
    }
}
