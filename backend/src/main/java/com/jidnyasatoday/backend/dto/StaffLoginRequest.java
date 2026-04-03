package com.jidnyasatoday.backend.dto;

import lombok.Data;

@Data
public class StaffLoginRequest {
    private String userId;
    private String password;
}
