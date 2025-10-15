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
