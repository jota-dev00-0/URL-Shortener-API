CREATE TABLE shortened_url
(
    id           BIGSERIAL    PRIMARY KEY,
    original_url TEXT         NOT NULL,
    short_code   VARCHAR(10)  NOT NULL UNIQUE,
    access_count BIGINT       NOT NULL DEFAULT 0,
    created_at   TIMESTAMP    NOT NULL DEFAULT NOW(),
    active       BOOLEAN      NOT NULL DEFAULT TRUE
);

CREATE INDEX idx_shortened_url_short_code ON shortened_url (short_code);
CREATE INDEX idx_shortened_url_active     ON shortened_url (active);