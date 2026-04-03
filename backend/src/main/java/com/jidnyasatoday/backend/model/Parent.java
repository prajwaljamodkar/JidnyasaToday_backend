package com.jidnyasatoday.backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "parents")
public class Parent {

    @Id
    @Column(name = "uid", nullable = false, unique = true)
    private String uid;

    @Column(name = "phone")
    private String phone;

    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

    @Column(name = "address")
    private String address;

    @Column(name = "school_id")
    private String schoolId;

    @Column(name = "role")
    private String role;

    @Column(name = "is_profile_complete")
    private boolean isProfileComplete;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "parent_children", joinColumns = @JoinColumn(name = "parent_uid"))
    @Column(name = "child_id")
    private List<String> children = new ArrayList<>();

    @Column(name = "fcm_token")
    private String fcmToken;

    @Column(name = "student_name")
    private String studentName;

    @Column(name = "date_of_birth")
    private String dateOfBirth;

    @Column(name = "student_class")
    private String studentClass;

    @Column(name = "section")
    private String section;

    @Column(name = "school_name")
    private String schoolName;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "last_login_at")
    private LocalDateTime lastLoginAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        lastLoginAt = LocalDateTime.now();
    }
}
