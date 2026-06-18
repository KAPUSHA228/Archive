package org.asni.survey.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface SurveyJpaRepository extends JpaRepository<SurveyEntity, UUID> {}
