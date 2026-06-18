package org.asni.survey.domain.exception;

public class SurveyNotPublishedException extends RuntimeException {
    public SurveyNotPublishedException() {
        super("Survey is not published");
    }
}
