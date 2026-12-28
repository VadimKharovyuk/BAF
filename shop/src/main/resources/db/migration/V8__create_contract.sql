-- Договор предприятия. Копия из BAF, магазин его не редактирует
CREATE TABLE contract (
    id                 bigserial     PRIMARY KEY,
    company_id         bigint        NOT NULL UNIQUE REFERENCES company (id),
    number             varchar(50)   NOT NULL,
    valid_from         date          NOT NULL,
    valid_until        date          NOT NULL,
    payment_type       varchar(20)   NOT NULL CHECK (payment_type IN ('PREPAYMENT', 'DEFERRED')),
    deferral_days      integer       NOT NULL CHECK (deferral_days >= 0),
    credit_limit       numeric(12,2) NOT NULL CHECK (credit_limit >= 0),
    manager_name       varchar(255)  NOT NULL,
    manager_email      varchar(255)  NOT NULL,
    manager_phone      varchar(30)   NOT NULL,
    manager_photo      bytea,
    manager_photo_type varchar(20),
    file               bytea         NOT NULL,     -- PDF из BAF
    updated_at         timestamptz   NOT NULL DEFAULT now(),
    CHECK (valid_until >= valid_from)
);
