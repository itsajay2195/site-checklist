-- A checklist template is a reusable list. Projects will get their own copy later.
CREATE TABLE checklist_template (
    id              UUID PRIMARY KEY,
    company_id      UUID         REFERENCES company (id), -- NULL = standard list, shared by every company
    stage           VARCHAR(20)  NOT NULL CHECK (stage IN ('DESIGN', 'CONSTRUCTION')),
    name            VARCHAR(200) NOT NULL,
    position        INT          NOT NULL,
    default_enabled BOOLEAN      NOT NULL,
    created_at      TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at      TIMESTAMPTZ  NOT NULL DEFAULT now(),
    deleted_at      TIMESTAMPTZ
);

CREATE TABLE template_item (
    id          UUID PRIMARY KEY,
    template_id UUID         NOT NULL REFERENCES checklist_template (id),
    parent_id   UUID         REFERENCES template_item (id), -- NULL = top-level item
    title       VARCHAR(500) NOT NULL,
    position    INT          NOT NULL,
    created_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at  TIMESTAMPTZ  NOT NULL DEFAULT now(),
    deleted_at  TIMESTAMPTZ
);

CREATE INDEX checklist_template_company_id_idx ON checklist_template (company_id);
CREATE INDEX template_item_template_id_idx ON template_item (template_id);
