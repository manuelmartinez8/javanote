package com.app.javanotes.controller;

import com.app.javanotes.model.Topic;
import com.app.javanotes.service.TopicService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class DashboardController {

    private final TopicService topicService;

    @GetMapping("/")
    public String dashboard(
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        Page<Topic> topics = topicService.getTopics(page);

        model.addAttribute("topics", topics);
        model.addAttribute("currentPage", page);

        return "dashboard";
    }
}