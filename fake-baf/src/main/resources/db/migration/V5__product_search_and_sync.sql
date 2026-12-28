-- Причина, по которой магазин не принял товар
ALTER TABLE baf_product ADD COLUMN reject_reason varchar(500);

-- Товары, ожидающие отправки: планировщик не перебирает всю таблицу
CREATE INDEX baf_product_pending_idx ON baf_product (external_id) WHERE version > sent_version;

-- Поиск по части строки по артикулу, названию и бренду
CREATE EXTENSION IF NOT EXISTS pg_trgm;
CREATE INDEX baf_product_name_trgm_idx ON baf_product USING gin (lower(name) gin_trgm_ops);
CREATE INDEX baf_product_sku_trgm_idx ON baf_product USING gin (lower(sku) gin_trgm_ops);
CREATE INDEX baf_product_brand_trgm_idx ON baf_product USING gin (lower(brand) gin_trgm_ops);
