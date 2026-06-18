package org.asni.survey.domain.port.out;

import org.asni.survey.domain.model.Survey;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SurveyRepository {
    Survey save(Survey survey);
    Optional<Survey> findById(UUID id);
    List<Survey> findAll();
    void deleteById(UUID id);
    boolean existsById(UUID id);
}
