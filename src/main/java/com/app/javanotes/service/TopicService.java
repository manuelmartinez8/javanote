package com.app.javanotes.service;

import com.app.javanotes.model.Topic;
import com.app.javanotes.repository.TopicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TopicService {

    private final TopicRepository topicRepository;

    public Page<Topic> getTopics(int page) {

        Pageable pageable = PageRequest.of(page, 12);

        return topicRepository.findAll(pageable);
    }
    public Page<Topic> findAll(int page) {
        Pageable pageable = PageRequest.of(page, 5);
        return topicRepository.findAll(pageable);
    }

    public Topic save(Topic topic) {
        return topicRepository.save(topic);
    }

    public Topic findById(Long id) {
        return topicRepository.findById(id).orElseThrow();
    }

    public void delete(Long id) {
        topicRepository.deleteById(id);
    }
}