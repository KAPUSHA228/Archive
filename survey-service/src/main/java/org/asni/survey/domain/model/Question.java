package org.asni.survey.domain.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Question {
    private UUID id;
    private String text;
    private QuestionType type;
    private int orderIndex;
    private boolean required;
    private List<AnswerOption> options;

    public Question(UUID id, String text, QuestionType type, int orderIndex, boolean required) {
        this.id = id;
        this.text = text;
        this.type = type;
        this.orderIndex = orderIndex;
        this.required = required;
        this.options = new ArrayList<>();
    }

    public void addOption(AnswerOption option) {
        this.options.add(option);
    }

    public UUID getId() { return id; }
    public String getText() { return text; }
    public QuestionType getType() { return type; }
    public int getOrderIndex() { return orderIndex; }
    public boolean isRequired() { return required; }
    public List<AnswerOption> getOptions() { return List.copyOf(options); }
}
