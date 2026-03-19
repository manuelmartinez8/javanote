package com.app.javanotes.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ThemeDTO {

    private Long id;
    private String title;
    private String description;
    private String imagePath;
    private Long topicId;


}