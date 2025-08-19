package com.foro.hub.api.rest.topic;

import java.time.LocalDateTime;

public record DataTopicSummary(
        Long id,
        String title,
        String course,
        String author,
        Status status,
        LocalDateTime creationDate,
        int answers
) {
    public static DataTopicSummary from(Topic t){
        return new DataTopicSummary(
                t.getId(),
                t.getTitle(),
                t.getCourse().getName(),
                t.getAuthor().getName(),
                t.getStatus(),
                t.getCreationDate(),
                t.getResponses() != null ? t.getResponses().size() : 0
        );
    }
}
