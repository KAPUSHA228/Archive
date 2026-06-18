package org.asni.survey.domain.model;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class SurveyResponse {
    private final UUID id;
    private final UUID surveyId;
    private final UUID respondentId;
    private final String respondentUsername;
    private final List<QuestionAnswer> answers;
    private final Instant submittedAt;

    public SurveyResponse(UUID id, UUID surveyId, UUID respondentId, String respondentUsername,
                          List<QuestionAnswer> answers, Instant submittedAt) {
        this.id = id;
        this.surveyId = surveyId;
        this.respondentId = respondentId;
        this.respondentUsername = respondentUsername;
        this.answers = List.copyOf(answers);
        this.submittedAt = submittedAt;
    }

    public static SurveyResponse create(UUID surveyId, UUID respondentId, String respondentUsername,
                                        List<QuestionAnswer> answers) {
        return new SurveyResponse(UUID.randomUUID(), surveyId, respondentId, respondentUsername, answers, Instant.now());
    }

    public UUID getId() { return id; }
    public UUID getSurveyId() { return surveyId; }
    public UUID getRespondentId() { return respondentId; }
    public String getRespondentUsername() { return respondentUsername; }
    public List<QuestionAnswer> getAnswers() { return answers; }
    public Instant getSubmittedAt() { return submittedAt; }
}
