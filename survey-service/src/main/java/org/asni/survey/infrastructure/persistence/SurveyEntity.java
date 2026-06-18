package org.asni.survey.infrastructure.persistence;

import jakarta.persistence.*;
import org.asni.survey.domain.model.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "surveys")
class SurveyEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "text")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private SurveyStatus status;

    @Column(name = "created_by", nullable = false)
    private UUID createdBy;

    @OneToMany(mappedBy = "survey", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @OrderBy("orderIndex ASC")
    private List<QuestionEntity> questions = new ArrayList<>();

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected SurveyEntity() {}

    static SurveyEntity fromDomain(Survey survey) {
        SurveyEntity e = new SurveyEntity();
        e.id = survey.getId();
        e.title = survey.getTitle();
        e.description = survey.getDescription();
        e.status = survey.getStatus();
        e.createdBy = survey.getCreatedBy();
        e.createdAt = survey.getCreatedAt();
        e.updatedAt = survey.getUpdatedAt();
        return e;
    }

    Survey toDomain() {
        List<Question> domainQuestions = questions.stream().map(QuestionEntity::toDomain).toList();
        return Survey.reconstitute(id, title, description, status, createdBy, domainQuestions, createdAt, updatedAt);
    }

    UUID getId() { return id; }
    List<QuestionEntity> getQuestions() { return questions; }
    void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
    void setStatus(SurveyStatus status) { this.status = status; }
    void setTitle(String title) { this.title = title; }
    void setDescription(String description) { this.description = description; }
}
