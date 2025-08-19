package com.foro.hub.api.rest.controller;

import com.foro.hub.api.rest.topic.*;
import com.foro.hub.api.rest.user.User;
import com.foro.hub.api.rest.user.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/topics")
public class TopicController {

    @Autowired private TopicRepository topicRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private CourseRepository courseRepository;

    @PostMapping
    @Transactional
    public ResponseEntity<?> create(@RequestBody @Valid DataCreateTopic data){
        var author = userRepository.findById(data.userId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        var course = courseRepository.findByName(data.course().name())
                .orElseGet(() -> courseRepository.save(new Course(data.course())));

        var topic = new Topic(data, (User) author, course);
        var saved = topicRepository.save(topic);
        return ResponseEntity.created(URI.create("/topics/" + saved.getId()))
                .body(DataTopicDetail.from(saved));
    }

    @GetMapping
    public ResponseEntity<Page<DataTopicSummary>> list(Pageable pageable){
        var page = topicRepository.findAll(pageable).map(DataTopicSummary::from);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DataTopicDetail> get(@PathVariable Long id){
        return topicRepository.findById(id)
                .map(DataTopicDetail::from)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody @Valid DataUpdateTopic data) {
        var topic = topicRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Topic not found"));

        if (data.title() != null){
            topic.setTitle(data.title());
        }
        if (data.message() != null){
            topic.setMessage(data.message());
        }
        if (data.status() != null){
            topic.setStatus(data.status());
        }

        return ResponseEntity.ok(DataTopicDetail.from(topic));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<?> delete(@PathVariable Long id) {
        var topic = topicRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Topic not found"));

        topicRepository.delete(topic);
        return ResponseEntity.noContent().build();
    }

}
