-- liquibase formatted sql

-- changeset duy:20260424-002
CREATE TABLE addresses (
                           id          UUID          NOT NULL DEFAULT gen_random_uuid(),
                           user_id     UUID          NOT NULL,
                           full_name   VARCHAR(100)  NOT NULL,
                           phone       VARCHAR(20)   NOT NULL,
                           street      TEXT          NOT NULL,
                           ward        VARCHAR(100)  NOT NULL,
                           district    VARCHAR(100)  NOT NULL,
                           city        VARCHAR(100)  NOT NULL,
                           is_default  BOOLEAN       NOT NULL DEFAULT false,
                           created_at  TIMESTAMP     NOT NULL DEFAULT now(),

                           CONSTRAINT pk_addresses PRIMARY KEY (id),
                           CONSTRAINT fk_addresses_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE INDEX idx_addresses_user_id ON addresses(user_id);

-- rollback DROP TABLE addresses;