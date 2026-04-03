package com.jidnyasatoday.backend.repository;

import com.jidnyasatoday.backend.model.Parent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParentRepository extends JpaRepository<Parent, String> {
    Optional<Parent> findByUid(String uid);
    Optional<Parent> findByPhone(String phone);
}
