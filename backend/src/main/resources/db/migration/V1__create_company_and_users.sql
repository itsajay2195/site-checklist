CREATE TABLE company (
    id         UUID PRIMARY KEY,
    name       VARCHAR(200) NOT NULL,
    created_at TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ  NOT NULL DEFAULT now(),
    deleted_at TIMESTAMPTZ
);

-- "users" is plural because "user" is a reserved word in PostgreSQL
CREATE TABLE users (
    id            UUID PRIMARY KEY,
    company_id    UUID         NOT NULL REFERENCES company (id),
    name          VARCHAR(200) NOT NULL,
    email         VARCHAR(320) NOT NULL,
    password_hash VARCHAR(100) NOT NULL,
    role          VARCHAR(20)  NOT NULL CHECK (role IN ('ADMIN', 'MEMBER')),
    created_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at    TIMESTAMPTZ  NOT NULL DEFAULT now(),
    deleted_at    TIMESTAMPTZ
);

CREATE UNIQUE INDEX users_email_unique ON users (lower(email));
CREATE INDEX users_company_id_idx ON users (company_id);
