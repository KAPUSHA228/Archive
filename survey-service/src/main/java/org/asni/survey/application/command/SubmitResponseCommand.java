package org.asni.survey.application.command;

import java.util.List;
import java.util.UUID;

public record SubmitResponseCommand(
    UUID surveyId,
    UUID respondentId,
    String respondentUsername,
    List<AnswerCommand> answers
) {
    public record AnswerCommand(
        UUID questionId,
        String textValue,
        List<UUID> selectedOptionIds,
        Integer scaleValue
    ) {}
}
