package org.asni.survey.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateSurveyRequest(
    @NotBlank String title,
    String description
) {}
