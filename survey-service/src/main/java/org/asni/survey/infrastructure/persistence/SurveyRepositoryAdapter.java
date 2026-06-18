package org.asni.survey.infrastructure.persistence;

import org.asni.survey.domain.model.Survey;
import org.asni.survey.domain.port.out.SurveyRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
class SurveyRepositoryAdapter implements SurveyRepository {

    private final SurveyJpaRepository jpa;

    SurveyRepositoryAdapter(SurveyJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Survey save(Survey survey) {
        SurveyEntity entity = SurveyEntity.fromDomain(survey);
        return jpa.save(entity).toDomain();
    }

    @Override
    public Optional<Survey> findById(UUID id) {
        return jpa.findById(id).map(SurveyEntity::toDomain);
    }

    @Override
    public List<Survey> findAll() {
        return jpa.findAll().stream().map(SurveyEntity::toDomain).toList();
    }

    @Override
    public void deleteById(UUID id) {
        jpa.deleteById(id);
    }

    @Override
    public boolean existsById(UUID id) {
        return jpa.existsById(id);
    }
}
