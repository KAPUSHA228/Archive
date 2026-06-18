package org.asni.survey.application.service;

import org.asni.survey.domain.exception.SurveyNotFoundException;
import org.asni.survey.domain.model.Survey;
import org.asni.survey.domain.port.in.SurveyUseCase;
import org.asni.survey.domain.port.out.SurveyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class SurveyService implements SurveyUseCase {

    private final SurveyRepository repository;

    public SurveyService(SurveyRepository repository) {
        this.repository = repository;
    }

    @Override
    public Survey create(String title, String description, UUID createdBy) {
        return repository.save(Survey.create(title, description, createdBy));
    }

    @Override
    @Transactional(readOnly = true)
    public Survey findById(UUID id) {
        return repository.findById(id).orElseThrow(() -> new SurveyNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Survey> findAll() {
        return repository.findAll();
    }

    @Override
    public Survey update(UUID id, String title, String description) {
        Survey survey = findById(id);
        if (title != null) survey.updateTitle(title);
        if (description != null) survey.updateDescription(description);
        return repository.save(survey);
    }

    @Override
    public Survey publish(UUID id) {
        Survey survey = findById(id);
        survey.publish();
        return repository.save(survey);
    }

    @Override
    public Survey close(UUID id) {
        Survey survey = findById(id);
        survey.close();
        return repository.save(survey);
    }

    @Override
    public void delete(UUID id) {
        if (!repository.existsById(id)) throw new SurveyNotFoundException(id);
        repository.deleteById(id);
    }
}
