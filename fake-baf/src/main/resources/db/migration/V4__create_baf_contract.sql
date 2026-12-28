-- Номера договоров Д-000001
CREATE SEQUENCE baf_contract_seq;

-- Договор контрагента, у каждого один
CREATE TABLE baf_contract (
    company_id         varchar(36)   PRIMARY KEY REFERENCES baf_company (external_id),
    number             varchar(50)   NOT NULL UNIQUE,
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
    file               bytea         NOT NULL,      -- сформированный PDF
    CHECK (valid_until >= valid_from)
);
