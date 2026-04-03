package com.jidnyasatoday.backend.repository;

import com.jidnyasatoday.backend.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByParentId(String parentId);
    List<Student> findByParentIdOrderByNameAsc(String parentId);
}
