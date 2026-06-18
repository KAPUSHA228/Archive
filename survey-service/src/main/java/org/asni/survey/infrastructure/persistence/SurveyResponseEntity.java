package org.asni.survey.infrastructure.persistence;

import jakarta.persistence.*;
import org.asni.survey.domain.model.QuestionAnswer;
import org.asni.survey.domain.model.SurveyResponse;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "survey_responses")
class SurveyResponseEntity {

    @Id
    private UUID id;

    @Column(name = "survey_id", nullable = false)
    private UUID surveyId;

    @Column(name = "respondent_id", nullable = false)
    private UUID respondentId;

    @Column(name = "respondent_username", nullable = false)
    private String respondentUsername;

    @OneToMany(mappedBy = "response", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<QuestionAnswerEntity> answers = new ArrayList<>();

    @Column(name = "submitted_at", nullable = false)
    private Instant submittedAt;

    protected SurveyResponseEntity() {}

    static SurveyResponseEntity fromDomain(SurveyResponse r) {
        SurveyResponseEntity e = new SurveyResponseEntity();
        e.id = r.getId();
        e.surveyId = r.getSurveyId();
        e.respondentId = r.getRespondentId();
        e.respondentUsername = r.getRespondentUsername();
        e.submittedAt = r.getSubmittedAt();
        r.getAnswers().forEach(a -> {
            QuestionAnswerEntity ae = QuestionAnswerEntity.fromDomain(a, e);
            e.answers.add(ae);
        });
        return e;
    }

    SurveyResponse toDomain() {
        List<QuestionAnswer> domainAnswers = answers.stream().map(QuestionAnswerEntity::toDomain).toList();
        return new SurveyResponse(id, surveyId, respondentId, respondentUsername, domainAnswers, submittedAt);
    }
}
