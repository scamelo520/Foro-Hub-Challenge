package com.foro.hub.api.rest.topic;

import jakarta.validation.constraints.NotNull;

public record DataUpdateTopic(
        String title,
        String message,
        Status status
) {}
