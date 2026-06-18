package org.asni.survey.infrastructure.persistence;

import jakarta.persistence.*;
import org.asni.survey.domain.model.QuestionAnswer;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "question_answers")
class QuestionAnswerEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "response_id", nullable = false)
    private SurveyResponseEntity response;

    @Column(name = "question_id", nullable = false)
    private UUID questionId;

    @Column(name = "text_value", columnDefinition = "text")
    private String textValue;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "selected_option_ids", columnDefinition = "jsonb")
    private List<UUID> selectedOptionIds;

    @Column(name = "scale_value")
    private Integer scaleValue;

    protected QuestionAnswerEntity() {}

    static QuestionAnswerEntity fromDomain(QuestionAnswer a, SurveyResponseEntity response) {
        QuestionAnswerEntity e = new QuestionAnswerEntity();
        e.id = a.getId();
        e.response = response;
        e.questionId = a.getQuestionId();
        e.textValue = a.getTextValue();
        e.selectedOptionIds = a.getSelectedOptionIds();
        e.scaleValue = a.getScaleValue();
        return e;
    }

    QuestionAnswer toDomain() {
        return new QuestionAnswer(id, questionId, textValue, selectedOptionIds, scaleValue);
    }
}
