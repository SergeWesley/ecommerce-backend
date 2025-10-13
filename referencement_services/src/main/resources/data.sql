-- Put everything in the 'referencement' schema
SET search_path TO referencement;

-- ==========================
-- Categories
-- ==========================
INSERT INTO referencement.categories (name) VALUES
  ('Fruits'),
  ('Dairy'),
  ('Houseware')
ON CONFLICT DO NOTHING;

-- ==========================
-- Products
-- ==========================
-- IMPORTANT: 'type' must match your ProductType enum values (Classic, PERISHABLE)
INSERT INTO referencement.products (reference, name, price, type) VALUES
  ('REF-BAN',  'Banana',         2.50, 'PERISHABLE'),
  ('REF-MILK', 'Whole Milk 1L',  1.39, 'PERISHABLE'),
  ('REF-MUG',  'Ceramic Mug',    4.99, 'Classic')
ON CONFLICT DO NOTHING;

-- ==========================
-- Product–Category links (many-to-many)
-- ==========================
INSERT INTO referencement.product_categories (product_id, category_id)
SELECT p.id, c.id
FROM referencement.products p, referencement.categories c
WHERE p.reference = 'REF-BAN' AND c.name = 'Fruits'
ON CONFLICT DO NOTHING;

INSERT INTO referencement.product_categories (product_id, category_id)
SELECT p.id, c.id
FROM referencement.products p, referencement.categories c
WHERE p.reference = 'REF-MILK' AND c.name = 'Dairy'
ON CONFLICT DO NOTHING;

INSERT INTO referencement.product_categories (product_id, category_id)
SELECT p.id, c.id
FROM referencement.products p, referencement.categories c
WHERE p.reference = 'REF-MUG' AND c.name = 'Houseware'
ON CONFLICT DO NOTHING;

-- ==========================
-- Stock entries
-- ==========================
INSERT INTO referencement.stock_entries (product_reference, product_name, qty, expiration_date, lot)
VALUES ('REF-BAN', 'Banana', 80, CURRENT_DATE + INTERVAL '10 days', 'LOT-BAN-10D');

INSERT INTO referencement.stock_entries (product_reference, product_name, qty, expiration_date, lot)
VALUES ('REF-MILK', 'Whole Milk 1L', 120, CURRENT_DATE + INTERVAL '20 days', 'LOT-MILK-20D');

INSERT INTO referencement.stock_entries (product_reference, product_name, qty, expiration_date, lot)
VALUES ('REF-MUG', 'Ceramic Mug', 40, NULL, 'LOT-MUG-30D');
