package com.foro.hub.api.rest.topic;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DataCreateResponse(
        @NotBlank String message,
        @NotNull Long topicId,
        @NotNull Long userId
) {}
