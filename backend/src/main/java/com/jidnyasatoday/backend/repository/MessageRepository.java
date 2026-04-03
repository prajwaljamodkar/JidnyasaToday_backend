package com.jidnyasatoday.backend.repository;

import com.jidnyasatoday.backend.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByFromUidOrderByCreatedAtDesc(String fromUid);
    List<Message> findByToUidOrderByCreatedAtDesc(String toUid);
    List<Message> findByFromUidOrToUidOrderByCreatedAtDesc(String fromUid, String toUid);
}
