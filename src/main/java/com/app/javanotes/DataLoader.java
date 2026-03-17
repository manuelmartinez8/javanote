package com.app.javanotes;

import com.app.javanotes.model.Topic;
import com.app.javanotes.repository.TopicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final TopicRepository topicRepository;

    @Override
    public void run(String... args) {

        if(topicRepository.count() == 0){
            System.out.println("Iniciando.. .. ... ....");
/*
           topicRepository.save(new Topic(null,"Kafka"));
            topicRepository.save(new Topic(null,"Arquitectura hexagonal (DDD)"));
            topicRepository.save(new Topic(null,"MongoDB"));
            topicRepository.save(new Topic(null,"Junit/Mockito"));
            topicRepository.save(new Topic(null,"Pipelines CI/CD"));
            topicRepository.save(new Topic(null,"Spring Batch"));
            topicRepository.save(new Topic(null,"Docker"));
            topicRepository.save(new Topic(null,"Control de Versiones"));
            topicRepository.save(new Topic(null,"Maven"));
            topicRepository.save(new Topic(null,"Java Standar"));
            topicRepository.save(new Topic(null,"Spring Security"));
            topicRepository.save(new Topic(null,"Quarkus"));
            topicRepository.save(new Topic(null,"Spring Boot"));
            topicRepository.save(new Topic(null,"JPA"));
            topicRepository.save(new Topic(null,"Java Streams"));
            topicRepository.save(new Topic(null,"Concurrency"));
            topicRepository.save(new Topic(null,"Collections"));*/
        }

    }
}