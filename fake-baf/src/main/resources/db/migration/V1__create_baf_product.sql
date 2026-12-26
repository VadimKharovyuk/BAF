-- Товары фейкового BAF
CREATE TABLE baf_product (
    external_id  varchar(36)   PRIMARY KEY,
    sku          varchar(64)   NOT NULL UNIQUE,
    name         varchar(255)  NOT NULL,
    brand        varchar(100),
    price        numeric(12,2) NOT NULL CHECK (price >= 0),
    currency     char(3)       NOT NULL DEFAULT 'UAH',
    stock        integer       NOT NULL CHECK (stock >= 0),
    active       boolean       NOT NULL DEFAULT true,
    updated_at   timestamptz   NOT NULL DEFAULT now(),
    -- товар нужно отправить в магазин, если version > sent_version
    version      bigint        NOT NULL DEFAULT 1,
    sent_version bigint        NOT NULL DEFAULT 0
);
