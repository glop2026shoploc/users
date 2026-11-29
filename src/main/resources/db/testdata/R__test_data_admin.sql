-- Compte administrateur de test, chargé avec le profil "local" comme R__test_data.sql
-- (lancé après lui, il réutilise la ville de Lille).
--    admin@test.fr   mot de passe : Motdepasse1!

INSERT INTO users (user_id, email, first_name, last_name, data_usage_consent)
VALUES ('00000000-0000-0000-0000-000000000505', 'admin@test.fr', 'Marius', 'Admin', true)
ON CONFLICT DO NOTHING;

-- Même hash BCrypt de "Motdepasse1!" que dans R__test_data.sql
INSERT INTO credentials (credential_id, user_id, password)
VALUES ('00000000-0000-0000-0000-000000000805', '00000000-0000-0000-0000-000000000505', '$2a$10$U07sEl5M880II7HnvtGkXuK7CBpRayzkC1hzFjRh70mBeR8Xo8chy')
ON CONFLICT DO NOTHING;

INSERT INTO admin (admin_id, user_id, city_id)
VALUES ('00000000-0000-0000-0000-000000000901', '00000000-0000-0000-0000-000000000505', '00000000-0000-0000-0000-000000000102')
ON CONFLICT DO NOTHING;
