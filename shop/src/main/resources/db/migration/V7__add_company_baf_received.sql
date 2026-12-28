-- Когда BAF подтвердил получение заявки. Статус при этом остаётся PENDING: решения ещё нет
ALTER TABLE company ADD COLUMN baf_received_at timestamptz;

-- companies/new отдаёт только заявки, которые BAF ещё не получил
DROP INDEX company_pending_idx;
CREATE INDEX company_new_idx ON company (created_at) WHERE status = 'PENDING' AND baf_received_at IS NULL;
