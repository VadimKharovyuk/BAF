-- Заявки и контрагенты на стороне BAF
CREATE TABLE baf_company (
    external_id   varchar(36)  PRIMARY KEY,          -- ID контрагента, назначает BAF
    edrpou        varchar(10)  NOT NULL UNIQUE,
    name          varchar(255) NOT NULL,
    legal_address varchar(500) NOT NULL,
    iban          varchar(29)  NOT NULL,
    vat_payer     boolean      NOT NULL,
    ipn           varchar(12),
    contact_name  varchar(255) NOT NULL,
    email         varchar(255) NOT NULL,
    phone         varchar(30)  NOT NULL,
    registered_at timestamptz  NOT NULL,             -- когда подана на сайте
    received_at   timestamptz  NOT NULL DEFAULT now(),
    status        varchar(20)  NOT NULL CHECK (status IN ('PENDING', 'APPROVED', 'REJECTED', 'BLOCKED')),
    acknowledged  boolean      NOT NULL DEFAULT false, -- магазин принял наш ack
    decision_sent boolean      NOT NULL DEFAULT false  -- магазин принял решение
);
