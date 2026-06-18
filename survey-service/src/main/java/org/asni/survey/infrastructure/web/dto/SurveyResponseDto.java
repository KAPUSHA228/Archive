package org.asni.survey.infrastructure.web.dto;

import org.asni.survey.domain.model.QuestionAnswer;
import org.asni.survey.domain.model.SurveyResponse;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record SurveyResponseDto(
    UUID id,
    UUID surveyId,
    UUID respondentId,
    String respondentUsername,
    List<QuestionAnswerDto> answers,
    Instant submittedAt
) {
    public static SurveyResponseDto from(SurveyResponse r) {
        return new SurveyResponseDto(
            r.getId(), r.getSurveyId(), r.getRespondentId(), r.getRespondentUsername(),
            r.getAnswers().stream().map(QuestionAnswerDto::from).toList(),
            r.getSubmittedAt()
        );
    }

    public record QuestionAnswerDto(UUID questionId, String textValue, List<UUID> selectedOptionIds, Integer scaleValue) {
        public static QuestionAnswerDto from(QuestionAnswer a) {
            return new QuestionAnswerDto(a.getQuestionId(), a.getTextValue(), a.getSelectedOptionIds(), a.getScaleValue());
        }
    }
}
