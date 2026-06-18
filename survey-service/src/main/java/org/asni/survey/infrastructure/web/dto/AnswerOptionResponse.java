package org.asni.survey.infrastructure.web.dto;

import org.asni.survey.domain.model.AnswerOption;

import java.util.UUID;

public record AnswerOptionResponse(UUID id, String text, int orderIndex) {
    public static AnswerOptionResponse from(AnswerOption o) {
        return new AnswerOptionResponse(o.getId(), o.getText(), o.getOrderIndex());
    }
}
