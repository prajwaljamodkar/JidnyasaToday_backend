package com.jidnyasatoday.backend.dto;

import lombok.Data;

@Data
public class SendMessageRequest {
    private String toUid;
    private String message;
}
