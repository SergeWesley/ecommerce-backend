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
-- (Your entities don’t have created_at -> do not include)
INSERT INTO referencement.products (reference, name, price, type) VALUES
  ('PROD-001','Yaourt nature Bio', 2.50,'PERISHABLE'),
  ('PROD-002','Lait demi-écrémé 1L',1.80,'PERISHABLE'),
  ('PROD-003','Pâtes spaghetti 500g',1.20,'Classic'),
  ('PROD-004','Tomates en grappe', 3.50,'PERISHABLE'),
  ('PROD-005','Eau minérale 1.5L', 0.80,'Classic'),
  ('PROD-006','Poulet fermier', 8.90,'PERISHABLE'),
  ('PROD-007','Riz basmati 1kg', 2.30,'Classic'),
  ('PROD-008','Jus d''orange 1L', 2.80,'PERISHABLE'),
  ('PROD-009','Pain de mie', 1.50,'PERISHABLE'),
  ('PROD-010','Huile d''olive 75cl',5.90,'Classic')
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


INSERT INTO referencement.stock_entries (product_reference, product_name, qty, expiration_date, lot)
VALUES ('REF-BAN', 'Banana', 80, CURRENT_DATE + INTERVAL '10 days', 'LOT-BAN-10D');

INSERT INTO referencement.stock_entries (product_reference, product_name, qty, expiration_date, lot)
VALUES ('REF-MILK', 'Whole Milk 1L', 120, CURRENT_DATE + INTERVAL '20 days', 'LOT-MILK-20D');

INSERT INTO referencement.stock_entries (product_reference, product_name, qty, expiration_date, lot)
VALUES ('REF-MUG', 'Ceramic Mug', 40, NULL, 'LOT-MUG-30D');
-- Stock entries (requires: referencement.stock_entries with NOT NULL UNIQUE(lot))
-- Perishables
INSERT INTO referencement.stock_entries (product_reference, product_name, qty, expiration_date, lot)
SELECT p.reference, p.name, 100, CURRENT_DATE + INTERVAL '10 days', 'LOT-' || p.reference || '-001'
FROM referencement.products p
WHERE p.reference IN ('PROD-001','PROD-002','PROD-004','PROD-006')
ON CONFLICT (lot) DO NOTHING;

INSERT INTO referencement.stock_entries (product_reference, product_name, qty, expiration_date, lot)
SELECT p.reference, p.name, 50, CURRENT_DATE + INTERVAL '15 days', 'LOT-' || p.reference || '-002'
FROM referencement.products p
WHERE p.reference IN ('PROD-008','PROD-009')
ON CONFLICT (lot) DO NOTHING;

-- Classics (no expiration_date)
INSERT INTO referencement.stock_entries (product_reference, product_name, qty, lot)
SELECT p.reference, p.name, 200, 'LOT-' || p.reference || '-001'
FROM referencement.products p
WHERE p.type='Classic'
ON CONFLICT (lot) DO NOTHING;

-- ===========================
-- AUTH seed
-- ===========================
-- (requires: auth.users with UNIQUE(username) or UNIQUE(email))
INSERT INTO auth.users (username, password, email, role, created_at) VALUES
  ('admin',    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'admin@example.com',   'ADMIN',   NOW()),
  ('employe1', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'employe@example.com', 'EMPLOYE', NOW()),
  ('client1',  '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'client1@example.com', 'CLIENT',  NOW()),
  ('client2',  '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'client2@example.com', 'CLIENT',  NOW())
ON CONFLICT DO NOTHING;

-- ===========================
-- PROMOTIONS seed
-- ===========================
-- promotions.promotions_produit exists when promotion_services runs
INSERT INTO promotions.promotions_produit
  (produit_id, date_debut, date_fin, reduction_pourcentage, reduction_valeur)
SELECT p.id, CURRENT_DATE, CURRENT_DATE + INTERVAL '7 days', 10.00, NULL
FROM referencement.products p
WHERE p.reference IN ('PROD-003','PROD-007')
ON CONFLICT DO NOTHING;
