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
INSERT INTO referencement.products (reference, name, price, previous_price, base_price, type) VALUES
  ('PROD-001', 'Yaourt nature', 0.99, NULL, 0.99, 'Perishable'),
  ('PROD-002', 'Lait demi-écrémé', 1.20, NULL, 1.20, 'Perishable'),
  ('PROD-003', 'Pâtes spaghetti', 1.50, NULL, 1.50, 'Classic'),
  ('PROD-004', 'Pommes de terre', 2.00, NULL, 2.00, 'Perishable'),
  ('PROD-005', 'Eau minérale 1.5L', 0.80, NULL, 0.80, 'Classic'),
  ('PROD-006', 'Filet de poulet', 5.00, NULL, 5.00, 'Perishable'),
  ('PROD-007', 'Riz basmati', 2.50, NULL, 2.50, 'Classic'),
  ('PROD-008', 'Jus d\'orange 1L', 1.80, NULL, 1.80, 'Perishable'),
  ('PROD-009', 'Pain de mie', 1.30, NULL, 1.30, 'Perishable'),
  ('PROD-010', 'Huile d\'olive 500ml', 4.00, NULL, 4.00, 'Classic')

-- Product brands (requires: referencement.product_brands)
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Danone' FROM referencement.products p WHERE p.reference='PROD-001'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Candia' FROM referencement.products p WHERE p.reference='PROD-002'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Barilla' FROM referencement.products p WHERE p.reference='PROD-003'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Prince de Bretagne' FROM referencement.products p WHERE p.reference='PROD-004'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Evian' FROM referencement.products p WHERE p.reference='PROD-005'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Le Gaulois' FROM referencement.products p WHERE p.reference='PROD-006'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Taureau Ailé' FROM referencement.products p WHERE p.reference='PROD-007'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Tropicana' FROM referencement.products p WHERE p.reference='PROD-008'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Harrys' FROM referencement.products p WHERE p.reference='PROD-009'
ON CONFLICT DO NOTHING;
INSERT INTO referencement.product_brands (product_id, brands)
SELECT p.id, 'Puget' FROM referencement.products p WHERE p.reference='PROD-010'
ON CONFLICT DO NOTHING;

-- Product ↔ Category (requires: referencement.product_categories PK(product_id,category_id))
INSERT INTO referencement.product_categories (product_id, category_id)
SELECT p.id, c.id FROM referencement.products p
JOIN referencement.categories c ON TRUE
WHERE (p.reference='PROD-001' AND c.name='Produits laitiers')
   OR (p.reference='PROD-002' AND c.name='Produits laitiers')
   OR (p.reference='PROD-003' AND c.name='Épicerie')
   OR (p.reference='PROD-004' AND c.name='Fruits et légumes')
   OR (p.reference='PROD-005' AND c.name='Boissons')
   OR (p.reference='PROD-006' AND c.name='Viandes et poissons')
   OR (p.reference='PROD-007' AND c.name='Épicerie')
   OR (p.reference='PROD-008' AND c.name='Boissons')
   OR (p.reference='PROD-009' AND c.name='Épicerie')
   OR (p.reference='PROD-010' AND c.name='Épicerie')
ON CONFLICT DO NOTHING;


-- Stock entries (requires: referencement.stock_entries with NOT NULL UNIQUE(lot))
-- Perishables
INSERT INTO referencement.stock_entries (product_id, qty, expiration_date, lot)
SELECT p.id, 100, CURRENT_DATE + INTERVAL '10 days', 'LOT-' || p.reference || '-001'
FROM referencement.products p
WHERE p.reference IN ('PROD-001','PROD-002','PROD-004','PROD-006')
ON CONFLICT (lot) DO NOTHING;

INSERT INTO referencement.stock_entries (product_id, qty, expiration_date, lot)
SELECT p.id, 50, CURRENT_DATE + INTERVAL '15 days', 'LOT-' || p.reference || '-002'
FROM referencement.products p
WHERE p.reference IN ('PROD-008','PROD-009')
ON CONFLICT (lot) DO NOTHING;

-- Classics (no expiration_date)
INSERT INTO referencement.stock_entries (product_id, qty, lot)
SELECT p.id, 200, 'LOT-' || p.reference || '-001'
FROM referencement.products p
WHERE p.type='Classic'
ON CONFLICT (lot) DO NOTHING;