package org.asni.survey.infrastructure.web.dto;

import org.asni.survey.domain.model.Survey;
import org.asni.survey.domain.model.SurveyStatus;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record SurveyResponse(
    UUID id,
    String title,
    String description,
    SurveyStatus status,
    UUID createdBy,
    List<QuestionResponse> questions,
    Instant createdAt,
    Instant updatedAt
) {
    public static SurveyResponse from(org.asni.survey.domain.model.Survey s) {
        return new SurveyResponse(
            s.getId(), s.getTitle(), s.getDescription(), s.getStatus(), s.getCreatedBy(),
            s.getQuestions().stream().map(QuestionResponse::from).toList(),
            s.getCreatedAt(), s.getUpdatedAt()
        );
    }
}
