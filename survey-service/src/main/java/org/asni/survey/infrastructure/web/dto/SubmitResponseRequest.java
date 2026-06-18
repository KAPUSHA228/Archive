package org.asni.survey.infrastructure.web.dto;

import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public record SubmitResponseRequest(
    @NotNull List<AnswerRequest> answers
) {
    public record AnswerRequest(
        @NotNull UUID questionId,
        String textValue,
        List<UUID> selectedOptionIds,
        Integer scaleValue
    ) {}
}
