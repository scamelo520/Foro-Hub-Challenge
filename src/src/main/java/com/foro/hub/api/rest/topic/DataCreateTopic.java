package com.foro.hub.api.rest.topic;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record DataCreateTopic(
        @NotBlank String title,
        @NotBlank String message,
        @NotNull Long userId,
        @NotNull DataCourse course,
        LocalDateTime creationDate
) {}
