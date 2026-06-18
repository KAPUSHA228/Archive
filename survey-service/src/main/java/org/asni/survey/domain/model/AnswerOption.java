package org.asni.survey.domain.model;

import java.util.UUID;

public class AnswerOption {
    private UUID id;
    private String text;
    private int orderIndex;

    public AnswerOption(UUID id, String text, int orderIndex) {
        this.id = id;
        this.text = text;
        this.orderIndex = orderIndex;
    }

    public UUID getId() { return id; }
    public String getText() { return text; }
    public int getOrderIndex() { return orderIndex; }
}
