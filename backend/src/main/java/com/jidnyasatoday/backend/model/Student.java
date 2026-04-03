package com.jidnyasatoday.backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "roll_number")
    private String rollNumber;

    @Column(name = "class_name")
    private String className;

    @Column(name = "section")
    private String section;

    @Column(name = "parent_id")
    private String parentId;

    @Column(name = "school_id")
    private String schoolId;

    @Column(name = "date_of_birth")
    private String dateOfBirth;

    @Column(name = "profile_photo")
    private String profilePhoto;

    @Column(name = "admission_date")
    private String admissionDate;

    @Column(name = "attendance_status")
    private String attendanceStatus;

    @Column(name = "mood")
    private String mood;
}
