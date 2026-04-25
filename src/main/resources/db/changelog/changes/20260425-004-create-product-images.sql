-- liquibase formatted sql

-- changeset duy:20260424-005
CREATE TABLE product_images (
                                id          UUID          NOT NULL DEFAULT gen_random_uuid(),
                                product_id  UUID          NOT NULL,
                                url         TEXT          NOT NULL,
                                alt_text    VARCHAR(255),
                                sort_order  INTEGER       NOT NULL DEFAULT 0,
                                created_at  TIMESTAMP     NOT NULL DEFAULT now(),

                                CONSTRAINT pk_product_images PRIMARY KEY (id),
                                CONSTRAINT fk_product_images_product FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
);

CREATE INDEX idx_product_images_product_id ON product_images(product_id);

-- rollback DROP TABLE product_images;