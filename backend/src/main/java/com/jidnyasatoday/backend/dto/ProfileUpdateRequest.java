package com.jidnyasatoday.backend.dto;

import lombok.Data;

@Data
public class ProfileUpdateRequest {
    private String name;
    private String email;
    private String studentName;
    private String dob;
    private String studentClass;
    private String section;
    private String schoolName;
    private String schoolId;
}
