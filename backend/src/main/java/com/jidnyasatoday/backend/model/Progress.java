package com.jidnyasatoday.backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Progress {
    private Long id;
    private Long studentId;
    private String skill;
    private int score;
    private String remarks;
}