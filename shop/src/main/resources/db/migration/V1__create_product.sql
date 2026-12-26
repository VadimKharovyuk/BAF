-- Товары магазина. Заполняются только через API
CREATE TABLE product (
    id                bigserial     PRIMARY KEY,
    external_id       varchar(36)   NOT NULL UNIQUE,  -- ID товара в BAF
    sku               varchar(64)   NOT NULL,
    name              varchar(255)  NOT NULL,
    brand             varchar(100),
    price             numeric(12,2) NOT NULL CHECK (price >= 0),
    currency          char(3)       NOT NULL,
    stock             integer       NOT NULL CHECK (stock >= 0),
    active            boolean       NOT NULL,
    source_updated_at timestamptz   NOT NULL,         -- когда изменён в BAF
    created_at        timestamptz   NOT NULL DEFAULT now(),
    updated_at        timestamptz   NOT NULL DEFAULT now()
);
