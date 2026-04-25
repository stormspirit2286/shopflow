-- liquibase formatted sql

-- changeset duy:20260424-009
CREATE TABLE reviews (
                         id          UUID        NOT NULL DEFAULT gen_random_uuid(),
                         user_id     UUID        NOT NULL,
                         product_id  UUID        NOT NULL,
                         order_id    UUID,
                         rating      INTEGER     NOT NULL CHECK (rating BETWEEN 1 AND 5),
                         comment     TEXT,
                         created_at  TIMESTAMP   NOT NULL DEFAULT now(),

                         CONSTRAINT pk_reviews PRIMARY KEY (id),
                         CONSTRAINT uk_reviews_user_product UNIQUE (user_id, product_id),
                         CONSTRAINT fk_reviews_user    FOREIGN KEY (user_id)    REFERENCES users(id)    ON DELETE CASCADE,
                         CONSTRAINT fk_reviews_product FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE,
                         CONSTRAINT fk_reviews_order   FOREIGN KEY (order_id)   REFERENCES orders(id)   ON DELETE SET NULL
);

CREATE INDEX idx_reviews_product_id ON reviews(product_id);
CREATE INDEX idx_reviews_user_id    ON reviews(user_id);

-- rollback DROP TABLE reviews;