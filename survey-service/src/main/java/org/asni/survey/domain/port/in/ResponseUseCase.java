package org.asni.survey.domain.port.in;

import org.asni.survey.domain.model.SurveyResponse;
import org.asni.survey.application.command.SubmitResponseCommand;

import java.util.List;
import java.util.UUID;

public interface ResponseUseCase {
    SurveyResponse submit(SubmitResponseCommand command);
    List<SurveyResponse> findBySurveyId(UUID surveyId);
}
