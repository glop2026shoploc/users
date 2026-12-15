-- =========================================================
--  Contenu du site — chargé dans TOUS les environnements (dev, Docker, serveur)
--  (spring.flyway.locations dans application.yml).
--  Ce qui doit apparaître sur le site va ici. Les comptes, commandes et autres
--  données pour tester vont dans db/testdata (profil "local" uniquement).
--  Script répétable : Flyway le rejoue quand son contenu change ;
--  ON CONFLICT DO NOTHING évite les doublons (pour modifier une ligne existante, ajouter un UPDATE).
-- =========================================================

-- Pays et villes du référentiel (les adresses des commerces du catalogue y font référence)

INSERT INTO country (country_id, name)
VALUES ('00000000-0000-0000-0000-000000000001', 'Pays Imaginaire')
ON CONFLICT DO NOTHING;

INSERT INTO city (city_id, name, zip_code, country_id)
VALUES ('00000000-0000-0000-0000-000000000101', 'Ville Imaginaire', '99250', '00000000-0000-0000-0000-000000000001')
ON CONFLICT DO NOTHING;

INSERT INTO country (country_id, name)
VALUES ('00000000-0000-0000-0000-000000000002', 'France')
ON CONFLICT DO NOTHING;

INSERT INTO city (city_id, name, zip_code, country_id)
VALUES ('00000000-0000-0000-0000-000000000102', 'Lille', '59000', '00000000-0000-0000-0000-000000000002')
ON CONFLICT DO NOTHING;

-- ---------------------------------------------------------
--  Jean Dupont : client de Lille présent sur le site (dev ET serveur).
--  Email : jean.dupont@shoploc.fr. Le mot de passe n'est PAS dans le repo, seulement son hash BCrypt :
--  demandez-le à l'équipe. client_id 1601 : il sert aussi dans commande (portefeuille) et fidelity (points).
-- ---------------------------------------------------------

INSERT INTO users (user_id, email, first_name, last_name, data_usage_consent)
VALUES ('00000000-0000-0000-0000-000000001501', 'jean.dupont@shoploc.fr', 'Jean', 'Dupont', true)
ON CONFLICT DO NOTHING;

INSERT INTO credentials (credential_id, user_id, password)
VALUES ('00000000-0000-0000-0000-000000001801', '00000000-0000-0000-0000-000000001501',
        '$2a$10$9pDUDZLroJX58Q8Dx5rwIu.VhmplUv4HSbAJGTE0sUXgNsksuZ6IC')
ON CONFLICT DO NOTHING;

INSERT INTO client (client_id, user_id, city_id)
VALUES ('00000000-0000-0000-0000-000000001601', '00000000-0000-0000-0000-000000001501', '00000000-0000-0000-0000-000000000102')
ON CONFLICT DO NOTHING;
