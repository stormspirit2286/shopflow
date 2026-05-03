-- liquibase formatted sql

-- changeset duy:20260430-011
ALTER TABLE products
    ADD CONSTRAINT uk_products_name UNIQUE (name);

-- rollback ALTER TABLE products DROP CONSTRAINT uk_products_name;
