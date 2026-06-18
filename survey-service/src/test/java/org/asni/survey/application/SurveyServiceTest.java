package org.asni.survey.application;

import org.asni.survey.application.service.SurveyService;
import org.asni.survey.domain.exception.SurveyNotFoundException;
import org.asni.survey.domain.model.Survey;
import org.asni.survey.domain.model.SurveyStatus;
import org.asni.survey.domain.port.out.SurveyRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SurveyServiceTest {

    @Mock
    private SurveyRepository repository;

    @InjectMocks
    private SurveyService service;

    @Test
    void create_savesSurveyAsDraft() {
        UUID userId = UUID.randomUUID();
        Survey survey = Survey.create("Test", "Desc", userId);
        when(repository.save(any())).thenReturn(survey);

        Survey result = service.create("Test", "Desc", userId);

        assertThat(result.getStatus()).isEqualTo(SurveyStatus.DRAFT);
        assertThat(result.getTitle()).isEqualTo("Test");
    }

    @Test
    void findById_notFound_throws() {
        UUID id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(id))
            .isInstanceOf(SurveyNotFoundException.class);
    }

    @Test
    void publish_changeStatusToPublished() {
        UUID id = UUID.randomUUID();
        Survey survey = Survey.create("S", "D", UUID.randomUUID());
        when(repository.findById(id)).thenReturn(Optional.of(survey));
        when(repository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Survey published = service.publish(id);

        assertThat(published.getStatus()).isEqualTo(SurveyStatus.PUBLISHED);
    }

    @Test
    void delete_notFound_throws() {
        UUID id = UUID.randomUUID();
        when(repository.existsById(id)).thenReturn(false);

        assertThatThrownBy(() -> service.delete(id))
            .isInstanceOf(SurveyNotFoundException.class);
        verify(repository, never()).deleteById(any());
    }
}
