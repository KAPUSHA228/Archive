--liquibase formatted sql

--changeset asni:1-init
CREATE TABLE surveys (
    id          UUID         PRIMARY KEY,
    title       VARCHAR(255) NOT NULL,
    description TEXT,
    status      VARCHAR(20)  NOT NULL DEFAULT 'DRAFT',
    created_by  UUID         NOT NULL,
    created_at  TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMPTZ  NOT NULL DEFAULT NOW()
);

CREATE TABLE questions (
    id          UUID         PRIMARY KEY,
    survey_id   UUID         NOT NULL REFERENCES surveys(id) ON DELETE CASCADE,
    text        TEXT         NOT NULL,
    type        VARCHAR(20)  NOT NULL,
    order_index INT          NOT NULL,
    required    BOOLEAN      NOT NULL DEFAULT true
);

CREATE TABLE answer_options (
    id          UUID         PRIMARY KEY,
    question_id UUID         NOT NULL REFERENCES questions(id) ON DELETE CASCADE,
    text        VARCHAR(500) NOT NULL,
    order_index INT          NOT NULL
);

CREATE TABLE survey_responses (
    id                  UUID         PRIMARY KEY,
    survey_id           UUID         NOT NULL REFERENCES surveys(id) ON DELETE CASCADE,
    respondent_id       UUID         NOT NULL,
    respondent_username VARCHAR(100) NOT NULL,
    submitted_at        TIMESTAMPTZ  NOT NULL DEFAULT NOW()
);

CREATE TABLE question_answers (
    id                  UUID  PRIMARY KEY,
    response_id         UUID  NOT NULL REFERENCES survey_responses(id) ON DELETE CASCADE,
    question_id         UUID  NOT NULL,
    text_value          TEXT,
    selected_option_ids JSONB,
    scale_value         INT
);

CREATE INDEX idx_questions_survey_id ON questions(survey_id);
CREATE INDEX idx_survey_responses_survey_id ON survey_responses(survey_id);
CREATE INDEX idx_question_answers_response_id ON question_answers(response_id);
