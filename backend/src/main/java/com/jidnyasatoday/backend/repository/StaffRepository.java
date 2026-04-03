package com.jidnyasatoday.backend.repository;

import com.jidnyasatoday.backend.model.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {
    Optional<Staff> findByUserIdAndPassword(String userId, String password);
    Optional<Staff> findByUserId(String userId);
}
