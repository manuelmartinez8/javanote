package com.app.javanotes.controller;

import com.app.javanotes.dto.ThemeDTO;
import com.app.javanotes.mapper.ThemeMapper;
import com.app.javanotes.model.Theme;
import com.app.javanotes.model.Topic;
import com.app.javanotes.repository.ThemeRepository;
import com.app.javanotes.repository.TopicRepository;
import com.app.javanotes.service.ThemeService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
@RequestMapping("/themes")
@RequiredArgsConstructor
public class ThemeController {

    private static final Logger logger = LoggerFactory.getLogger(ThemeController.class);

    private final ThemeService themeService;
    private final TopicRepository topicRepository;
    private final ThemeRepository themeRepository;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/create")
    public String createForm(Model model) {

        model.addAttribute("theme", new ThemeDTO());
        model.addAttribute("topics", topicRepository.findAll());
        return "create-theme";
    }


    @GetMapping("/topic/{id}")
    public String themesByTopic(
            @PathVariable Long id,
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "title") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            Model model) {

                Sort sort = sortDir.equals("asc") ?
                Sort.by(sortField).ascending() :
                Sort.by(sortField).descending();

        Pageable pageable = PageRequest.of(page, 5, sort);

        Page<Theme> themes;

        if(!keyword.isEmpty()){
            themes = themeRepository
                    .findByTopicIdAndTitleContainingIgnoreCase(id, keyword, pageable);
        } else {
            themes = themeRepository
                    .findByTopicId(id, pageable);
        }

        Topic topic = topicRepository.findById(id).orElseThrow();

        model.addAttribute("topic", topic);
        model.addAttribute("themes", themes);
        model.addAttribute("keyword", keyword);
        model.addAttribute("currentPage", page);

        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);

        model.addAttribute("totalThemes", themes.getTotalElements());

        return "themes/list";
    }

    @PostMapping("/save")
    public String saveTheme(
            @ModelAttribute ThemeDTO theme,
            @RequestParam("image") MultipartFile file) {

        try {
            logger.info("Topic ID recibido: {}", theme.getTopicId());


            if (!file.isEmpty()) {
                String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
                Path uploadDir = Paths.get("uploads");

                if (!Files.exists(uploadDir)) {
                    Files.createDirectories(uploadDir);
                }

                Path filePath = uploadDir.resolve(fileName);
                Files.write(filePath, file.getBytes());
                theme.setImagePath("/" + fileName);
            }


            Topic topic = topicRepository.findById(theme.getTopicId())
                    .orElseThrow(() -> new RuntimeException("Topic not found with ID: " + theme.getTopicId()));


            themeRepository.save(ThemeMapper.toEntity(theme, topic));

            return "redirect:/";

        } catch (Exception e) {


            logger.error("Error saving theme: {}", e.getMessage(), e);

            // Opcional: redirigir a una página de error o mostrar mensaje
            return "error-page";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteTheme(@PathVariable Long id){

        Theme theme = themeRepository.findById(id)
                .orElseThrow();

        Long topicId = theme.getTopic().getId();

        themeRepository.deleteById(id);

        return "redirect:/themes/topic/" + topicId;
    }

    @GetMapping("/edit/{id}")
    public String editTheme(@PathVariable Long id, Model model){

        Theme theme = themeRepository.findById(id)
                .orElseThrow();

        model.addAttribute("theme", theme);

        model.addAttribute("topics", topicRepository.findAll());

        return "themes/create-theme";
    }

    @GetMapping("/{id}")
    public String viewTheme(@PathVariable Long id, Model model){

        Theme theme = themeRepository.findById(id)
                .orElseThrow();

        model.addAttribute("theme", theme);

        return "themes/detail";
    }
}
