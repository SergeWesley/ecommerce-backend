-- Insertion des utilisateurs dans le schéma auth
INSERT INTO auth.users (id, username, password, email, role, created_at) VALUES 
  (101, 'admin1', 'pass123', 'admin1@example.com', 'ADMIN', NOW()),
  (102, 'employe1', 'pass456', 'employe1@example.com', 'EMPLOYE', NOW()),
  (103, 'client1', 'pass789', 'client1@example.com', 'CLIENT', NOW());

-- Insertion des paniers dans le schéma promotions
INSERT INTO promotions.panier (utilisateur_id, montant_avant_reduction, montant_apres_reduction)
VALUES
  (101, 100.00, 90.00),
  (102, 150.00, 140.00),
  (103, 200.00, 180.00);
