package com.app.javanotes.controller;

import com.app.javanotes.model.Topic;
import com.app.javanotes.repository.TopicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/topics")
@RequiredArgsConstructor
public class TopicController {

    private final TopicRepository topicRepository;

    @GetMapping
    public String listTopics(
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        Pageable pageable = PageRequest.of(page, 6);

        Page<Topic> topics = topicRepository.findAll(pageable);

        model.addAttribute("topics", topics);
        model.addAttribute("currentPage", page);
        System.out.println("De Navbar a lista de topicos 2.. .. ... ....");
        return "topics/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {

        model.addAttribute("topic", new Topic());

        return "topics/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Topic topic) {

        topicRepository.save(topic);

        return "redirect:/topics";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {

        Topic topic = topicRepository.findById(id)
                .orElseThrow();

        model.addAttribute("topic", topic);

        return "topics/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {

        topicRepository.deleteById(id);

        return "redirect:/topics";
    }

}