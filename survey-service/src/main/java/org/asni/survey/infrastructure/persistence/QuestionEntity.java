package org.asni.survey.infrastructure.persistence;

import jakarta.persistence.*;
import org.asni.survey.domain.model.AnswerOption;
import org.asni.survey.domain.model.Question;
import org.asni.survey.domain.model.QuestionType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "questions")
class QuestionEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "survey_id", nullable = false)
    private SurveyEntity survey;

    @Column(nullable = false, columnDefinition = "text")
    private String text;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private QuestionType type;

    @Column(name = "order_index", nullable = false)
    private int orderIndex;

    @Column(nullable = false)
    private boolean required;

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @OrderBy("orderIndex ASC")
    private List<AnswerOptionEntity> options = new ArrayList<>();

    protected QuestionEntity() {}

    static QuestionEntity fromDomain(Question q, SurveyEntity survey) {
        QuestionEntity e = new QuestionEntity();
        e.id = q.getId();
        e.survey = survey;
        e.text = q.getText();
        e.type = q.getType();
        e.orderIndex = q.getOrderIndex();
        e.required = q.isRequired();
        return e;
    }

    Question toDomain() {
        Question q = new Question(id, text, type, orderIndex, required);
        options.stream()
            .map(o -> new AnswerOption(o.getId(), o.getText(), o.getOrderIndex()))
            .forEach(q::addOption);
        return q;
    }

    UUID getId() { return id; }
    List<AnswerOptionEntity> getOptions() { return options; }
    void setSurvey(SurveyEntity survey) { this.survey = survey; }
}
