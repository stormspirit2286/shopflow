-- liquibase formatted sql

-- changeset duy:20260424-006
CREATE TABLE cart_items (
                            id          UUID        NOT NULL DEFAULT gen_random_uuid(),
                            user_id     UUID        NOT NULL,
                            product_id  UUID        NOT NULL,
                            quantity    INTEGER     NOT NULL DEFAULT 1,
                            created_at  TIMESTAMP   NOT NULL DEFAULT now(),
                            updated_at  TIMESTAMP   NOT NULL DEFAULT now(),

                            CONSTRAINT pk_cart_items PRIMARY KEY (id),
                            CONSTRAINT uk_cart_items_user_product UNIQUE (user_id, product_id),
                            CONSTRAINT fk_cart_items_user    FOREIGN KEY (user_id)    REFERENCES users(id)    ON DELETE CASCADE,
                            CONSTRAINT fk_cart_items_product FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
);

CREATE INDEX idx_cart_items_user_id ON cart_items(user_id);

-- rollback DROP TABLE cart_items;