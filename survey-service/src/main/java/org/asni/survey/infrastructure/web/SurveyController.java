package org.asni.survey.infrastructure.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.asni.survey.application.command.SubmitResponseCommand;
import org.asni.survey.domain.port.in.ResponseUseCase;
import org.asni.survey.domain.port.in.SurveyUseCase;
import org.asni.survey.infrastructure.web.dto.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/surveys")
@Tag(name = "Surveys")
class SurveyController {

    private final SurveyUseCase surveyUseCase;
    private final ResponseUseCase responseUseCase;

    SurveyController(SurveyUseCase surveyUseCase, ResponseUseCase responseUseCase) {
        this.surveyUseCase = surveyUseCase;
        this.responseUseCase = responseUseCase;
    }

    @PostMapping
    @Operation(summary = "Create survey")
    ResponseEntity<SurveyResponse> create(@RequestBody @Valid CreateSurveyRequest req, Authentication auth) {
        UUID userId = (UUID) auth.getPrincipal();
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(SurveyResponse.from(surveyUseCase.create(req.title(), req.description(), userId)));
    }

    @GetMapping
    @Operation(summary = "List all surveys")
    ResponseEntity<List<SurveyResponse>> findAll() {
        return ResponseEntity.ok(surveyUseCase.findAll().stream().map(SurveyResponse::from).toList());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get survey by id")
    ResponseEntity<SurveyResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(SurveyResponse.from(surveyUseCase.findById(id)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update survey (DRAFT only)")
    ResponseEntity<SurveyResponse> update(@PathVariable UUID id, @RequestBody UpdateSurveyRequest req) {
        return ResponseEntity.ok(SurveyResponse.from(surveyUseCase.update(id, req.title(), req.description())));
    }

    @PostMapping("/{id}/publish")
    @Operation(summary = "Publish survey")
    ResponseEntity<SurveyResponse> publish(@PathVariable UUID id) {
        return ResponseEntity.ok(SurveyResponse.from(surveyUseCase.publish(id)));
    }

    @PostMapping("/{id}/close")
    @Operation(summary = "Close survey")
    ResponseEntity<SurveyResponse> close(@PathVariable UUID id) {
        return ResponseEntity.ok(SurveyResponse.from(surveyUseCase.close(id)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete survey")
    ResponseEntity<Void> delete(@PathVariable UUID id) {
        surveyUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/responses")
    @Operation(summary = "Submit response to survey")
    ResponseEntity<SurveyResponseDto> submitResponse(
        @PathVariable UUID id,
        @RequestBody @Valid SubmitResponseRequest req,
        Authentication auth
    ) {
        UUID userId = (UUID) auth.getPrincipal();
        String username = (String) auth.getCredentials();

        var command = new SubmitResponseCommand(
            id, userId, username,
            req.answers().stream()
                .map(a -> new SubmitResponseCommand.AnswerCommand(
                    a.questionId(), a.textValue(), a.selectedOptionIds(), a.scaleValue()
                ))
                .toList()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(SurveyResponseDto.from(responseUseCase.submit(command)));
    }

    @GetMapping("/{id}/responses")
    @Operation(summary = "Get all responses for survey")
    ResponseEntity<List<SurveyResponseDto>> getResponses(@PathVariable UUID id) {
        return ResponseEntity.ok(
            responseUseCase.findBySurveyId(id).stream().map(SurveyResponseDto::from).toList()
        );
    }
}
