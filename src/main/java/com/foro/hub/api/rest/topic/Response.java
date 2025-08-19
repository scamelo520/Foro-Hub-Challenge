package com.foro.hub.api.rest.topic;

import com.foro.hub.api.rest.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "responses")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Response {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @ManyToOne(optional = false)
    @JoinColumn(name = "topic_id")
    private Topic topic;

    private LocalDateTime creationDate = LocalDateTime.now();

    @ManyToOne(optional = false)
    @JoinColumn(name = "author_id")
    private User author;

    private boolean solution = false;
}
