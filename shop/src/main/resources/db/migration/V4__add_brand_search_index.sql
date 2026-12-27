-- Поиск по бренду. Без этого индекса из-за OR замедлился бы весь поиск
CREATE INDEX product_brand_trgm_idx ON product USING gin (lower(brand) gin_trgm_ops);
