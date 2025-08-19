package com.foro.hub.api.rest.topic;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DataCourse(
        @NotBlank String name,
        @NotNull Category category
) {}
