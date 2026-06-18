package org.asni.survey.domain.port.in;

import org.asni.survey.domain.model.Survey;

import java.util.List;
import java.util.UUID;

public interface SurveyUseCase {
    Survey create(String title, String description, UUID createdBy);
    Survey findById(UUID id);
    List<Survey> findAll();
    Survey update(UUID id, String title, String description);
    Survey publish(UUID id);
    Survey close(UUID id);
    void delete(UUID id);
}
