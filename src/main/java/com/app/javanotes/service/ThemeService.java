package com.app.javanotes.service;

import com.app.javanotes.model.Theme;
import com.app.javanotes.repository.ThemeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ThemeService {

    private final ThemeRepository themeRepository;



    public Theme save(Theme theme) {
        return themeRepository.save(theme);
    }
}
