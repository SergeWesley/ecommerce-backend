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
INSERT INTO referencement.products (reference, name, price, previous_price, type) VALUES
  ('PROD-001','Yaourt nature',0.99,0.99,'PERISHABLE'),
  ('PROD-002','Lait demi-écrémé',1.20,1.20,'PERISHABLE'),
  ('PROD-003','Pâtes penne',1.50,1.50,'Classic'),
  ('PROD-004','Pommes Golden',2.99,2.99,'PERISHABLE'),
  ('PROD-005','Eau minérale 1L',0.80,0.80,'Classic'),
  ('PROD-006','Filet de poulet',5.50,5.50,'PERISHABLE'),
  ('PROD-007','Sauce tomate basilic',1.10,1.10,'Classic'),
  ('PROD-008','Jus d''orange',2.00,2.00,'PERISHABLE'),
  ('PROD-009','Pain de mie complet',1.75,1.75,'PERISHABLE'),
  ('PROD-010','Huile d''olive vierge',6.00,6.00,'Classic')
ON CONFLICT DO NOTHING;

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