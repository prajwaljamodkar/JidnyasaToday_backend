package com.jidnyasatoday.backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActivityItem {
    private String category;
    private String title;
    private String categoryColor;
}
