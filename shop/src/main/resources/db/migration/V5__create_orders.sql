-- Номера заказов ORD-000001 берутся из этой последовательности
CREATE SEQUENCE order_number_seq;

CREATE TABLE customer_order (
    id              bigserial     PRIMARY KEY,
    number          varchar(20)   NOT NULL UNIQUE,
    customer_name   varchar(255)  NOT NULL,
    phone           varchar(30)   NOT NULL,
    status          varchar(20)   NOT NULL CHECK (status IN ('NEW', 'EXPORTED')),
    total           numeric(12,2) NOT NULL CHECK (total >= 0),
    created_at      timestamptz   NOT NULL DEFAULT now(),
    exported_at     timestamptz,           -- когда BAF подтвердил получение
    baf_document_id varchar(100)
);

-- BAF забирает новые заказы, старые первыми. Индекс только по NEW: их всегда мало
CREATE INDEX customer_order_new_idx ON customer_order (created_at) WHERE status = 'NEW';

CREATE TABLE order_item (
    id         bigserial     PRIMARY KEY,
    order_id   bigint        NOT NULL REFERENCES customer_order (id),
    product_id bigint        NOT NULL REFERENCES product (id),
    sku        varchar(64)   NOT NULL,     -- артикул, название и цена на момент заказа
    name       varchar(255)  NOT NULL,
    price      numeric(12,2) NOT NULL CHECK (price >= 0),
    quantity   integer       NOT NULL CHECK (quantity > 0)
);

CREATE INDEX order_item_order_idx ON order_item (order_id);
-- для подсчёта резерва по товару
CREATE INDEX order_item_product_idx ON order_item (product_id);
