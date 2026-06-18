package org.asni.survey.infrastructure.persistence;

import org.asni.survey.domain.model.SurveyResponse;
import org.asni.survey.domain.port.out.SurveyResponseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
class SurveyResponseRepositoryAdapter implements SurveyResponseRepository {

    private final SurveyResponseJpaRepository jpa;

    SurveyResponseRepositoryAdapter(SurveyResponseJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public SurveyResponse save(SurveyResponse response) {
        return jpa.save(SurveyResponseEntity.fromDomain(response)).toDomain();
    }

    @Override
    public List<SurveyResponse> findBySurveyId(UUID surveyId) {
        return jpa.findBySurveyId(surveyId).stream().map(SurveyResponseEntity::toDomain).toList();
    }

    @Override
    public boolean existsBySurveyIdAndRespondentId(UUID surveyId, UUID respondentId) {
        return jpa.existsBySurveyIdAndRespondentId(surveyId, respondentId);
    }
}
