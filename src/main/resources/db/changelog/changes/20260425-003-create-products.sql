-- liquibase formatted sql

-- changeset duy:20260424-004
CREATE TABLE products (
    id              UUID            NOT NULL DEFAULT gen_random_uuid(),
    name            VARCHAR(255)    NOT NULL,
    slug            VARCHAR(255)    NOT NULL,
    description     TEXT,
    price           DECIMAL(15,2)   NOT NULL,
    original_price  DECIMAL(15,2),
    stock_quantity  INTEGER         NOT NULL DEFAULT 0,
    version         INTEGER         NOT NULL DEFAULT 0,
    thumbnail_url   TEXT,
    category_id     UUID            NOT NULL,
    average_rating  DECIMAL(3,2)    NOT NULL DEFAULT 0,
    review_count    INTEGER         NOT NULL DEFAULT 0,
    sold_count      INTEGER         NOT NULL DEFAULT 0,
    is_active       BOOLEAN         NOT NULL DEFAULT true,
    created_at      TIMESTAMP       NOT NULL DEFAULT now(),
    updated_at      TIMESTAMP       NOT NULL DEFAULT now(),

    CONSTRAINT pk_products PRIMARY KEY (id),
    CONSTRAINT uk_products_slug UNIQUE (slug),
    CONSTRAINT fk_products_category FOREIGN KEY (category_id) REFERENCES categories(id)
);

CREATE INDEX idx_products_category_id ON products(category_id);
CREATE INDEX idx_products_slug        ON products(slug);
CREATE INDEX idx_products_is_active   ON products(is_active);
CREATE INDEX idx_products_price       ON products(price);

-- rollback DROP TABLE products;