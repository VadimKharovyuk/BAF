-- Журнал обмена с BAF: одна строка на каждую принятую пачку
CREATE TABLE integration_log (
    id         bigserial    PRIMARY KEY,
    endpoint   varchar(100) NOT NULL,
    received   integer      NOT NULL,
    accepted   integer      NOT NULL,
    rejected   integer      NOT NULL,
    error_text text,
    created_at timestamptz  NOT NULL DEFAULT now()
);
