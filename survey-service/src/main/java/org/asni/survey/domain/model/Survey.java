package org.asni.survey.domain.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Survey {
    private final UUID id;
    private String title;
    private String description;
    private SurveyStatus status;
    private final UUID createdBy;
    private List<Question> questions;
    private final Instant createdAt;
    private Instant updatedAt;

    private Survey(UUID id, String title, String description, SurveyStatus status,
                   UUID createdBy, List<Question> questions, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.createdBy = createdBy;
        this.questions = new ArrayList<>(questions);
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Survey create(String title, String description, UUID createdBy) {
        Instant now = Instant.now();
        return new Survey(UUID.randomUUID(), title, description, SurveyStatus.DRAFT, createdBy, List.of(), now, now);
    }

    public static Survey reconstitute(UUID id, String title, String description, SurveyStatus status,
                                      UUID createdBy, List<Question> questions, Instant createdAt, Instant updatedAt) {
        return new Survey(id, title, description, status, createdBy, questions, createdAt, updatedAt);
    }

    public void publish() {
        this.status = SurveyStatus.PUBLISHED;
        this.updatedAt = Instant.now();
    }

    public void close() {
        this.status = SurveyStatus.CLOSED;
        this.updatedAt = Instant.now();
    }

    public void updateTitle(String title) {
        this.title = title;
        this.updatedAt = Instant.now();
    }

    public void updateDescription(String description) {
        this.description = description;
        this.updatedAt = Instant.now();
    }

    public boolean isPublished() { return status == SurveyStatus.PUBLISHED; }

    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public SurveyStatus getStatus() { return status; }
    public UUID getCreatedBy() { return createdBy; }
    public List<Question> getQuestions() { return List.copyOf(questions); }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
