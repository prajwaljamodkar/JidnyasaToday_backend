package com.jidnyasatoday.backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "teacher_notes")
public class TeacherNote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "parent_id")
    private String parentId;

    @Column(name = "teacher_name")
    private String teacherName;

    @Column(name = "teacher_image")
    private String teacherImage;

    @Column(name = "note_text", columnDefinition = "TEXT")
    private String noteText;

    @Column(name = "date")
    private String date;

    @Column(name = "time")
    private String time;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
