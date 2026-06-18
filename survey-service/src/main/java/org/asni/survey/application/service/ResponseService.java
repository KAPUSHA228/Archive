package org.asni.survey.application.service;

import org.asni.survey.application.command.SubmitResponseCommand;
import org.asni.survey.domain.exception.SurveyNotFoundException;
import org.asni.survey.domain.exception.SurveyNotPublishedException;
import org.asni.survey.domain.model.QuestionAnswer;
import org.asni.survey.domain.model.Survey;
import org.asni.survey.domain.model.SurveyResponse;
import org.asni.survey.domain.port.in.ResponseUseCase;
import org.asni.survey.domain.port.out.SurveyRepository;
import org.asni.survey.domain.port.out.SurveyResponseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ResponseService implements ResponseUseCase {

    private final SurveyRepository surveyRepository;
    private final SurveyResponseRepository responseRepository;

    public ResponseService(SurveyRepository surveyRepository, SurveyResponseRepository responseRepository) {
        this.surveyRepository = surveyRepository;
        this.responseRepository = responseRepository;
    }

    @Override
    public SurveyResponse submit(SubmitResponseCommand command) {
        Survey survey = surveyRepository.findById(command.surveyId())
            .orElseThrow(() -> new SurveyNotFoundException(command.surveyId()));

        if (!survey.isPublished()) throw new SurveyNotPublishedException();

        List<QuestionAnswer> answers = command.answers().stream()
            .map(a -> new QuestionAnswer(
                UUID.randomUUID(),
                a.questionId(),
                a.textValue(),
                a.selectedOptionIds(),
                a.scaleValue()
            ))
            .toList();

        SurveyResponse response = SurveyResponse.create(
            command.surveyId(),
            command.respondentId(),
            command.respondentUsername(),
            answers
        );

        return responseRepository.save(response);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SurveyResponse> findBySurveyId(UUID surveyId) {
        if (!surveyRepository.existsById(surveyId)) throw new SurveyNotFoundException(surveyId);
        return responseRepository.findBySurveyId(surveyId);
    }
}
