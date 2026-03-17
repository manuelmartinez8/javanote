package com.app.javanotes.controller;

import com.app.javanotes.model.Topic;
import com.app.javanotes.repository.TopicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class TopicViewController {

    private final TopicRepository topicRepository;

    @GetMapping("/topics/list")
    public String topicsWithThemes(Model model){

        List<Topic> topics = topicRepository.findAll();

        model.addAttribute("topics", topics);
        System.out.println("De Navbar a lista de topicos.. .. ... ....");
        return "topics/topics-list";

    }
}