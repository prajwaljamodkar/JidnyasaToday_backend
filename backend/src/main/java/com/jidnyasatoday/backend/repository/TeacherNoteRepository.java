package com.jidnyasatoday.backend.repository;

import com.jidnyasatoday.backend.model.TeacherNote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeacherNoteRepository extends JpaRepository<TeacherNote, Long> {
    List<TeacherNote> findByParentIdOrderByCreatedAtDesc(String parentId);
}
