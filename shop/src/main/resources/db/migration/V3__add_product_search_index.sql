-- Поиск по части строки (like '%текст%') обычный индекс не ускоряет,
-- для этого нужен триграммный. Работает, если в строке поиска 3 символа и больше
CREATE EXTENSION IF NOT EXISTS pg_trgm;

CREATE INDEX product_name_trgm_idx ON product USING gin (lower(name) gin_trgm_ops);
CREATE INDEX product_sku_trgm_idx ON product USING gin (lower(sku) gin_trgm_ops);
