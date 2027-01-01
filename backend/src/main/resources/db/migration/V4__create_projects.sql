CREATE TABLE project (
    id          UUID PRIMARY KEY,
    company_id  UUID         NOT NULL REFERENCES company (id),
    name        VARCHAR(200) NOT NULL,
    address     VARCHAR(500),
    latitude    DOUBLE PRECISION,
    longitude   DOUBLE PRECISION,
    floor_count INT          NOT NULL,
    created_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    deleted_at  TIMESTAMPTZ
);

-- A project's own copy of a template, so changes here never touch the master list
CREATE TABLE project_checklist (
    id           UUID PRIMARY KEY,
    project_id   UUID         NOT NULL REFERENCES project (id),
    template_id  UUID         REFERENCES checklist_template (id), -- where it was copied from
    stage        VARCHAR(20)  NOT NULL CHECK (stage IN ('DESIGN', 'CONSTRUCTION')),
    name         VARCHAR(200) NOT NULL,
    position     INT          NOT NULL,
    floor_number INT,                  -- NULL = for the whole project
    enabled      BOOLEAN      NOT NULL, -- hidden lists are switched off, never deleted
    created_at   TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at   TIMESTAMPTZ  NOT NULL DEFAULT now(),
    deleted_at   TIMESTAMPTZ
);

CREATE TABLE project_item (
    id           UUID PRIMARY KEY,
    checklist_id UUID         NOT NULL REFERENCES project_checklist (id),
    parent_id    UUID         REFERENCES project_item (id),
    title        VARCHAR(500) NOT NULL,
    position     INT          NOT NULL,
    status       VARCHAR(20)  NOT NULL CHECK (status IN ('PENDING', 'IN_PROGRESS', 'PASS', 'FAIL', 'NOT_APPLICABLE')),
    remarks      VARCHAR(2000),
    updated_by   UUID         REFERENCES users (id),
    created_at   TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at   TIMESTAMPTZ  NOT NULL DEFAULT now(),
    deleted_at   TIMESTAMPTZ
);

-- One row for every change, so we know who did what and when
CREATE TABLE item_status_history (
    id         UUID PRIMARY KEY,
    item_id    UUID          NOT NULL REFERENCES project_item (id),
    status     VARCHAR(20)   NOT NULL,
    remarks    VARCHAR(2000),
    changed_by UUID          NOT NULL REFERENCES users (id),
    changed_at TIMESTAMPTZ   NOT NULL
);

CREATE INDEX project_company_id_idx ON project (company_id);
CREATE INDEX project_checklist_project_id_idx ON project_checklist (project_id);
CREATE INDEX project_item_checklist_id_idx ON project_item (checklist_id);
CREATE INDEX item_status_history_item_id_idx ON item_status_history (item_id);
