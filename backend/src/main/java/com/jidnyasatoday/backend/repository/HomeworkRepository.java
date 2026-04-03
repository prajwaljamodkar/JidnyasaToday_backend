package com.jidnyasatoday.backend.repository;

import com.jidnyasatoday.backend.model.Homework;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HomeworkRepository extends JpaRepository<Homework, Long> {
    List<Homework> findByClassNameOrderByDueDateDesc(String className);
    List<Homework> findByClassNameAndSectionOrderByDueDateDesc(String className, String section);
}
