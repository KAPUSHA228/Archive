package org.asni.survey.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

interface SurveyResponseJpaRepository extends JpaRepository<SurveyResponseEntity, UUID> {
    List<SurveyResponseEntity> findBySurveyId(UUID surveyId);
    boolean existsBySurveyIdAndRespondentId(UUID surveyId, UUID respondentId);
}
