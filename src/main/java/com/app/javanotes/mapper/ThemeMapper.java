package com.app.javanotes.mapper;

import com.app.javanotes.dto.ThemeDTO;
import com.app.javanotes.model.Theme;
import com.app.javanotes.model.Topic;

public class ThemeMapper {

    public static ThemeDTO toDTO(Theme theme) {
        ThemeDTO dto = new ThemeDTO();
        dto.setId(theme.getId());
        dto.setTitle(theme.getTitle());
        dto.setDescription(theme.getDescription());
        dto.setImagePath(theme.getImagePath());
        dto.setTopicId(theme.getTopic() != null ? theme.getTopic().getId() : null);
        return dto;
    }

    public static Theme toEntity(ThemeDTO dto, Topic topic) {
        Theme theme = new Theme();
        theme.setId(dto.getId());
        theme.setTitle(dto.getTitle());
        theme.setDescription(dto.getDescription());
        theme.setImagePath(dto.getImagePath());
        theme.setTopic(topic);
        return theme;
    }
}
