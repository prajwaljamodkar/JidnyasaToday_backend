package com.jidnyasatoday.backend.dto;

import com.jidnyasatoday.backend.model.Parent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String uid;
    private String phone;
    private boolean isProfileComplete;
    private boolean isNewUser;
    private Parent parentData;
    private String jwtToken;
}
