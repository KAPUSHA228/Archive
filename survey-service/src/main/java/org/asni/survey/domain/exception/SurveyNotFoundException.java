package org.asni.survey.domain.exception;

import java.util.UUID;

public class SurveyNotFoundException extends RuntimeException {
    public SurveyNotFoundException(UUID id) {
        super("Survey not found: " + id);
    }
}
