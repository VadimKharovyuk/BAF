-- Предприятие-клиент. Заводится при регистрации, проверяет его BAF
CREATE TABLE company (
    id            bigserial    PRIMARY KEY,
    external_id   varchar(36)  UNIQUE,            -- ID контрагента в BAF, появится после проверки
    name          varchar(255) NOT NULL,          -- назва
    edrpou        varchar(10)  NOT NULL UNIQUE    -- ЄДРПОУ (8 цифр) или РНОКПП для ФОП (10 цифр)
                  CHECK (edrpou ~ '^([0-9]{8}|[0-9]{10})$'),
    legal_address varchar(500) NOT NULL,          -- юридична адреса
    iban          varchar(29)  NOT NULL,          -- UA + 27 цифр
    vat_payer     boolean      NOT NULL,          -- платник ПДВ
    ipn           varchar(12),                    -- ІПН, только у плательщиков ПДВ
    status        varchar(20)  NOT NULL CHECK (status IN ('PENDING', 'APPROVED', 'REJECTED', 'BLOCKED')),
    created_at    timestamptz  NOT NULL DEFAULT now(),
    updated_at    timestamptz  NOT NULL DEFAULT now(),
    CHECK (NOT vat_payer OR ipn IS NOT NULL)
);

-- BAF забирает новые заявки, старые первыми
CREATE INDEX company_pending_idx ON company (created_at) WHERE status = 'PENDING';

-- Пользователь сайта. У предприятия их может быть несколько
CREATE TABLE app_user (
    id            bigserial    PRIMARY KEY,
    email         varchar(255) NOT NULL UNIQUE CHECK (email = lower(email)),  -- это и логин
    password_hash varchar(100) NOT NULL,          -- BCrypt, сам пароль не храним
    full_name     varchar(255) NOT NULL,          -- ПІБ
    phone         varchar(30)  NOT NULL,
    role          varchar(20)  NOT NULL CHECK (role IN ('CLIENT', 'ADMIN')),
    company_id    bigint       REFERENCES company (id),
    created_at    timestamptz  NOT NULL DEFAULT now(),
    CHECK (role <> 'CLIENT' OR company_id IS NOT NULL)  -- клиент всегда чей-то, админ нет
);

CREATE INDEX app_user_company_idx ON app_user (company_id);
