-- liquibase formatted sql
-- changeset duy:20260425-010

ALTER TABLE users
    RENAME COLUMN is_action TO is_active;
