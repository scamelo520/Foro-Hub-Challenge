package com.foro.hub.api.rest.controller;

import com.foro.hub.api.rest.topic.*;
import com.foro.hub.api.rest.user.User;
import com.foro.hub.api.rest.user.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/responses")
public class ResponseController {

    @Autowired private ResponseRepository responseRepository;
    @Autowired private TopicRepository topicRepository;
    @Autowired private UserRepository userRepository;

    @PostMapping
    @Transactional
    public ResponseEntity<DataResponse> create(@RequestBody @Valid DataCreateResponse data){
        var topic = topicRepository.findById(data.topicId())
                .orElseThrow(() -> new IllegalArgumentException("Topic not found"));
        var author = userRepository.findById(data.userId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        var r = new Response();
        r.setMessage(data.message());
        r.setTopic(topic);
        r.setAuthor((User) author);
        var saved = responseRepository.save(r);
        return ResponseEntity.ok(DataResponse.from(saved));
    }

    @PutMapping("/{id}/solution")
    @Transactional
    public ResponseEntity<DataResponse> markSolution(@PathVariable Long id){
        var response = responseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Response not found"));
        response.setSolution(true);
        var topic = response.getTopic();
        topic.setStatus(Status.SOLVED);
        var saved = responseRepository.save(response);
        return ResponseEntity.ok(DataResponse.from(saved));
    }
}
