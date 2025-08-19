package com.foro.hub.api.rest.topic;

import java.time.LocalDateTime;

public record DataResponseDetail(
        Long id,
        String message,
        Long topicId,
        String authorName,
        LocalDateTime creationDate,
        boolean solution
) {
    public DataResponseDetail(Response r){
        this(r.getId(), r.getMessage(), r.getTopic().getId(),
             r.getAuthor().getName(), r.getCreationDate(), r.isSolution());
    }
}
