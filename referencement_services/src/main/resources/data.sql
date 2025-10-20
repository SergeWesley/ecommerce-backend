-- Root data.sql (Postgres). Hibernate creates tables; this only seeds.
-- No DO $$ blocks; all statements are plain INSERTs with ON CONFLICT.

-- Create schemas (safe if they already exist)
CREATE SCHEMA IF NOT EXISTS auth;
CREATE SCHEMA IF NOT EXISTS promotions;
CREATE SCHEMA IF NOT EXISTS referencement;

-- ===========================
-- REFERENCEMENT seed
-- ===========================

-- Categories (requires: referencement.categories with UNIQUE(name))
INSERT INTO referencement.categories (name) VALUES
  ('Produits laitiers'),
  ('Fruits et légumes'),
  ('Viandes et poissons'),
  ('Épicerie'),
  ('Boissons'),
  ('Surgelés')
ON CONFLICT DO NOTHING;

-- Products (requires: referencement.products with UNIQUE(reference))
-- Products
INSERT INTO referencement.products (reference, name, price, previous_price, base_price, type) VALUES
  ('PROD-YN-001', 'Yaourt nature',        0.99, 0.99, 0.99, 'PERISHABLE'),
  ('PROD-YN-002', 'Yaourt nature',        0.99, 0.99, 0.99, 'PERISHABLE'),
  ('PROD-LDE-002', 'Lait demi-écrémé',     1.29, 1.29, 1.29, 'PERISHABLE'),
  ('PROD-PP-003', 'Pâtes penne',          2.49, 2.49, 2.49, 'Classic'),
  ('PROD-PDT-004', 'Pommes de terre',      3.99, 3.99, 3.99, 'PERISHABLE'),
  ('PROD-EM-005', 'Eau minérale 1.5L',    0.89, 0.89, 0.89, 'Classic'),
  ('PROD-BDP-006', 'Blanc de poulet',      5.49, 5.49, 5.49, 'PERISHABLE'),
  ('PROD-ST-007', 'Sauce tomate',         1.79, 1.79, 1.79, 'Classic'),
  ('PROD-JDO-008', 'Jus d''orange 1L',     2.19, 2.19, 2.19, 'PERISHABLE'),
  ('PROD-PDM-009', 'Pain de mie',          1.99, 1.99, 1.99, 'PERISHABLE'),
  ('PROD-HDO-010', 'Huile d''olive',       6.99, 6.99, 6.99, 'Classic')
ON CONFLICT DO NOTHING;

-- Product brands (requires: referencement.product_brands)
-- (Assumes brands is TEXT. If it's TEXT[], see the array version below.)
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Danone' FROM referencement.products p WHERE p.reference='PROD-YN-001'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Danone' FROM referencement.products p WHERE p.reference='PROD-YN-002'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Candia' FROM referencement.products p WHERE p.reference='PROD-LDE-002'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Barilla' FROM referencement.products p WHERE p.reference='PROD-PP-003'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Prince de Bretagne' FROM referencement.products p WHERE p.reference='PROD-PDT-004'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Evian' FROM referencement.products p WHERE p.reference='PROD-EM-005'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Le Gaulois' FROM referencement.products p WHERE p.reference='PROD-BDP-006'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Taureau Ailé' FROM referencement.products p WHERE p.reference='PROD-ST-007'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Tropicana' FROM referencement.products p WHERE p.reference='PROD-JDO-008'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Harrys' FROM referencement.products p WHERE p.reference='PROD-PDM-009'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Puget' FROM referencement.products p WHERE p.reference='PROD-HDO-010'
ON CONFLICT DO NOTHING;

-- If brands is TEXT[] instead, use these instead of the 10 inserts above:
-- INSERT INTO referencement.product_brands (product_id, brands)
-- SELECT p.id, ARRAY['Danone']::text[] FROM referencement.products p WHERE p.reference='PROD-YN-001' ON CONFLICT DO NOTHING;
-- ...and so on for each product.

-- Product ↔ Category (requires: referencement.product_categories PK(product_id,category_id))
INSERT INTO referencement.product_categories (product_id, category_id)
SELECT p.id, c.id FROM referencement.products p
JOIN referencement.categories c ON TRUE
WHERE (p.reference='PROD-YN-001' AND c.name='Produits laitiers')
   OR (p.reference='PROD-YN-002' AND c.name='Produits laitiers')
   OR (p.reference='PROD-LDE-002' AND c.name='Produits laitiers')
   OR (p.reference='PROD-PP-003' AND c.name='Épicerie')
   OR (p.reference='PROD-PDT-004' AND c.name='Fruits et légumes')
   OR (p.reference='PROD-EM-005' AND c.name='Boissons')
   OR (p.reference='PROD-BDP-006' AND c.name='Viandes et poissons')
   OR (p.reference='PROD-ST-007' AND c.name='Épicerie')
   OR (p.reference='PROD-JDO-008' AND c.name='Boissons')
   OR (p.reference='PROD-PDM-009' AND c.name='Épicerie')
   OR (p.reference='PROD-HDO-010' AND c.name='Épicerie')
ON CONFLICT DO NOTHING;

-- Stock entries (requires: referencement.stock_entries with NOT NULL UNIQUE(lot))
-- Perishables
INSERT INTO referencement.stock_entries (product_id, qty, expiration_date, lot)
SELECT p.id, 100, CURRENT_DATE + INTERVAL '10 days', 'LOT-' || p.reference || '-001'
FROM referencement.products p
WHERE p.reference IN ('PROD-YN-001','PROD-YN-002','PROD-LDE-002','PROD-PDT-004','PROD-BDP-006')
ON CONFLICT (lot) DO NOTHING;

INSERT INTO referencement.stock_entries (product_id, qty, expiration_date, lot)
SELECT p.id, 50, CURRENT_DATE + INTERVAL '15 days', 'LOT-' || p.reference || '-002'
FROM referencement.products p
WHERE p.reference IN ('PROD-JDO-008','PROD-PDM-009')
ON CONFLICT (lot) DO NOTHING;

-- Classics (no expiration_date)
INSERT INTO referencement.stock_entries (product_id, qty, lot)
SELECT p.id, 200, 'LOT-' || p.reference || '-001'
FROM referencement.products p
WHERE p.type='Classic'
ON CONFLICT (lot) DO NOTHING;
