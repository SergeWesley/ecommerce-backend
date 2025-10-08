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

  -- Insertion des items liés à chaque panier
INSERT INTO promotions.panier_item (panier_id, produit_id, quantite, prix_unitaire, reduction_appliquee)
VALUES
  (1, 1001, 2, 25.00, 0.0),
  (1, 1002, 1, 50.00, 5.0),
  (2, 1003, 3, 30.00, 3.0),
  (3, 1001, 1, 25.00, 0.0),
  (3, 1004, 4, 20.00, 4.0);
