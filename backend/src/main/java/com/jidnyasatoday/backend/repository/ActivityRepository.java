package com.jidnyasatoday.backend.repository;

import com.jidnyasatoday.backend.model.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, Long> {
    List<Activity> findByClassNameOrderByCreatedAtDesc(String className);
    List<Activity> findTop4ByClassNameOrderByCreatedAtDesc(String className);
}
