package com.jidnyasatoday.backend.repository;

import com.jidnyasatoday.backend.model.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {
    List<Announcement> findBySchoolIdOrderByCreatedAtDesc(String schoolId);
    List<Announcement> findBySchoolIdAndTargetClassInOrderByCreatedAtDesc(String schoolId, List<String> targetClasses);
}
