package org.asni.survey.infrastructure.persistence;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "answer_options")
class AnswerOptionEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private QuestionEntity question;

    @Column(nullable = false)
    private String text;

    @Column(name = "order_index", nullable = false)
    private int orderIndex;

    protected AnswerOptionEntity() {}

    UUID getId() { return id; }
    String getText() { return text; }
    int getOrderIndex() { return orderIndex; }
}
