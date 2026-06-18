package org.asni.survey.domain.port.out;

import org.asni.survey.domain.model.SurveyResponse;

import java.util.List;
import java.util.UUID;

public interface SurveyResponseRepository {
    SurveyResponse save(SurveyResponse response);
    List<SurveyResponse> findBySurveyId(UUID surveyId);
    boolean existsBySurveyIdAndRespondentId(UUID surveyId, UUID respondentId);
}
