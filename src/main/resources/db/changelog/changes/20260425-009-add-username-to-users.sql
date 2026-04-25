-- liquibase formatted sql
-- changeset duy:20260425-009

ALTER TABLE users
    ADD COLUMN username VARCHAR(50);

-- Backfill existing rows: dùng email làm username tạm thời
UPDATE users
SET username = email
WHERE username IS NULL;

ALTER TABLE users
    ALTER COLUMN username SET NOT NULL;

ALTER TABLE users
    ADD CONSTRAINT uk_users_username UNIQUE (username);
