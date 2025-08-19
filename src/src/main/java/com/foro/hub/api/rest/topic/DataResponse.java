package com.foro.hub.api.rest.topic;

import java.time.LocalDateTime;

public record DataResponse(
        Long id,
        String message,
        Long authorId,
        String author,
        LocalDateTime creationDate,
        boolean solution
) {
    public static DataResponse from(Response r){
        return new DataResponse(
                r.getId(),
                r.getMessage(),
                r.getAuthor().getId(),
                r.getAuthor().getName(),
                r.getCreationDate(),
                r.isSolution()
        );
    }
}
