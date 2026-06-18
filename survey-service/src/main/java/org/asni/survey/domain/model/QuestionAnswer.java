package org.asni.survey.domain.model;

import java.util.List;
import java.util.UUID;

public class QuestionAnswer {
    private final UUID id;
    private final UUID questionId;
    private final String textValue;
    private final List<UUID> selectedOptionIds;
    private final Integer scaleValue;

    public QuestionAnswer(UUID id, UUID questionId, String textValue, List<UUID> selectedOptionIds, Integer scaleValue) {
        this.id = id;
        this.questionId = questionId;
        this.textValue = textValue;
        this.selectedOptionIds = selectedOptionIds != null ? List.copyOf(selectedOptionIds) : List.of();
        this.scaleValue = scaleValue;
    }

    public UUID getId() { return id; }
    public UUID getQuestionId() { return questionId; }
    public String getTextValue() { return textValue; }
    public List<UUID> getSelectedOptionIds() { return selectedOptionIds; }
    public Integer getScaleValue() { return scaleValue; }
}
