package com.foro.hub.api.rest.topic;

import java.time.LocalDateTime;
import java.util.List;

public record DataTopicDetail(
        Long id,
        String title,
        String message,
        LocalDateTime creationDate,
        Status status,
        String course,
        Long authorId,
        String author,
        List<DataResponse> responses
) {
    public static DataTopicDetail from(Topic t){
        var resp = t.getResponses().stream().map(DataResponse::from).toList();
        return new DataTopicDetail(
                t.getId(),
                t.getTitle(),
                t.getMessage(),
                t.getCreationDate(),
                t.getStatus(),
                t.getCourse().getName(),
                t.getAuthor().getId(),
                t.getAuthor().getName(),
                resp
        );
    }
}
