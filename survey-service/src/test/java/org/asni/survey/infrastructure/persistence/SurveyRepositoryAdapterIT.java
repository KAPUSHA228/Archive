package org.asni.survey.infrastructure.persistence;

import org.asni.survey.TestcontainersConfig;
import org.asni.survey.domain.model.Survey;
import org.asni.survey.domain.model.SurveyStatus;
import org.asni.survey.domain.port.out.SurveyRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import({SurveyRepositoryAdapter.class, TestcontainersConfig.class})
class SurveyRepositoryAdapterIT {

    @Autowired
    private SurveyRepository repository;

    @Test
    void save_andFindById() {
        Survey survey = Survey.create("Title", "Desc", UUID.randomUUID());
        Survey saved = repository.save(survey);

        var found = repository.findById(saved.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Title");
        assertThat(found.get().getStatus()).isEqualTo(SurveyStatus.DRAFT);
    }

    @Test
    void publish_persistsStatus() {
        Survey survey = Survey.create("S", "D", UUID.randomUUID());
        Survey saved = repository.save(survey);

        saved.publish();
        repository.save(saved);

        var found = repository.findById(saved.getId()).orElseThrow();
        assertThat(found.getStatus()).isEqualTo(SurveyStatus.PUBLISHED);
    }

    @Test
    void delete_removesRecord() {
        Survey survey = Survey.create("S", "D", UUID.randomUUID());
        Survey saved = repository.save(survey);

        repository.deleteById(saved.getId());

        assertThat(repository.findById(saved.getId())).isEmpty();
    }
}
