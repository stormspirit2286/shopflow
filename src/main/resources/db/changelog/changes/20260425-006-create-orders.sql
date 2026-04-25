-- liquibase formatted sql

-- changeset duy:20260424-007
CREATE TABLE orders (
                        id                UUID            NOT NULL DEFAULT gen_random_uuid(),
                        order_number      VARCHAR(20)     NOT NULL,
                        user_id           UUID            NOT NULL,
                        status            VARCHAR(20)     NOT NULL DEFAULT 'PENDING',
                        total_amount      DECIMAL(15,2)   NOT NULL,
                        shipping_fee      DECIMAL(15,2)   NOT NULL DEFAULT 0,
                        final_amount      DECIMAL(15,2)   NOT NULL,
                        payment_method    VARCHAR(30)     NOT NULL,
                        payment_status    VARCHAR(20)     NOT NULL DEFAULT 'UNPAID',
                        shipping_address  JSONB           NOT NULL,
                        note              TEXT,
                        cancelled_reason  TEXT,
                        created_at        TIMESTAMP       NOT NULL DEFAULT now(),
                        updated_at        TIMESTAMP       NOT NULL DEFAULT now(),

                        CONSTRAINT pk_orders PRIMARY KEY (id),
                        CONSTRAINT uk_orders_order_number UNIQUE (order_number),
                        CONSTRAINT fk_orders_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE INDEX idx_orders_user_id      ON orders(user_id);
CREATE INDEX idx_orders_status       ON orders(status);
CREATE INDEX idx_orders_created_at   ON orders(created_at);
CREATE INDEX idx_orders_order_number ON orders(order_number);

-- rollback DROP TABLE orders;