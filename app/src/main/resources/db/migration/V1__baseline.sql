-- V1: baseline. Proves Flyway runs; real tables arrive in M0-B.
CREATE TABLE schema_marker (
    id         SMALLINT PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

INSERT INTO schema_marker (id) VALUES (1);