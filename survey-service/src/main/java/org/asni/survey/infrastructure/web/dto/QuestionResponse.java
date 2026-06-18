package org.asni.survey.infrastructure.web.dto;

import org.asni.survey.domain.model.Question;
import org.asni.survey.domain.model.QuestionType;

import java.util.List;
import java.util.UUID;

public record QuestionResponse(
    UUID id,
    String text,
    QuestionType type,
    int orderIndex,
    boolean required,
    List<AnswerOptionResponse> options
) {
    public static QuestionResponse from(Question q) {
        return new QuestionResponse(
            q.getId(), q.getText(), q.getType(), q.getOrderIndex(), q.isRequired(),
            q.getOptions().stream().map(AnswerOptionResponse::from).toList()
        );
    }
}
