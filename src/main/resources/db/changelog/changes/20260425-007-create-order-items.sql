-- liquibase formatted sql

-- changeset duy:20260424-008
CREATE TABLE order_items (
                             id              UUID            NOT NULL DEFAULT gen_random_uuid(),
                             order_id        UUID            NOT NULL,
                             product_id      UUID            NOT NULL,
                             product_name    VARCHAR(255)    NOT NULL,
                             product_image   TEXT,
                             price_at_time   DECIMAL(15,2)   NOT NULL,
                             quantity        INTEGER         NOT NULL,
                             subtotal        DECIMAL(15,2)   NOT NULL,

                             CONSTRAINT pk_order_items PRIMARY KEY (id),
                             CONSTRAINT fk_order_items_order   FOREIGN KEY (order_id)   REFERENCES orders(id)   ON DELETE CASCADE,
                             CONSTRAINT fk_order_items_product FOREIGN KEY (product_id) REFERENCES products(id)
);

CREATE INDEX idx_order_items_order_id   ON order_items(order_id);
CREATE INDEX idx_order_items_product_id ON order_items(product_id);

-- rollback DROP TABLE order_items;