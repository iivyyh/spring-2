-- ========== ROLES ==========
INSERT INTO roles(id, name) VALUES
  (1,'USER'),
  (2,'ADMIN')
ON DUPLICATE KEY UPDATE name=VALUES(name);

-- ========== USERS (BCrypt za "123") ==========
-- primer hash-a; koristi bilo koji valjan BCrypt ($2a/$2b)
-- $2a$10$E7Y8z3qg1u6v4D1v7l7nEuq9lKx5uY0VxwQOtyl0fR6Rr1xk2b8qe
INSERT INTO users(id,email,name,password,created_at) VALUES
 ('fg12','ivona@gmail.com','Ivona Djekic','$2a$10$E7Y8z3qg1u6v4D1v7l7nEuq9lKx5uY0VxwQOtyl0fR6Rr1xk2b8qe', CURRENT_TIMESTAMP),
 ('d504','pavle@gmail.com','Pavle Pavlovic','$2a$10$E7Y8z3qg1u6v4D1v7l7nEuq9lKx5uY0VxwQOtyl0fR6Rr1xk2b8qe', CURRENT_TIMESTAMP),
 ('6aea','mika@gmail.com','Mika Mikic','$2a$10$E7Y8z3qg1u6v4D1v7l7nEuq9lKx5uY0VxwQOtyl0fR6Rr1xk2b8qe', CURRENT_TIMESTAMP)
ON DUPLICATE KEY UPDATE email=VALUES(email), name=VALUES(name);

-- ========== USER_ROLES (JOIN) ==========
-- VARIJANTA 1 (preporučeno ako imaš UNIQUE(user_id, role_id)):
INSERT INTO user_roles(user_id, role_id) VALUES
  ('fg12',1),
  ('6aea',1),
  ('d504',2)
ON DUPLICATE KEY UPDATE role_id=VALUES(role_id);

-- Ako nemaš unique na (user_id, role_id), koristi OVO umesto prethodnog:
-- INSERT IGNORE INTO user_roles(user_id, role_id) VALUES
--   ('fg12',1),('6aea',1),('d504',2);

-- ========== CATEGORIES ==========
INSERT INTO categories(id,name) VALUES
 ('1','Plata'),
 ('2','Namirnice'),
 ('3','Edukacija'),
 ('4','Uplate'),
 ('5','Računi')
ON DUPLICATE KEY UPDATE name=VALUES(name);

-- ========== TRANSACTIONS ==========
-- Ako ti je tabela nazvana `transaction` i kolona `text` (rezervisane reči), koristi backtick-e:
INSERT INTO `transactions`(id,`title`,amount,category_id,account_id,created_at) VALUES
 ('1','Cveće',-15,'2','d504', CURRENT_TIMESTAMP),
 ('2','Plata',1000,'1','d504', CURRENT_TIMESTAMP),
 ('nqs0hzf','Račun za telefon',-50,'5','d504', CURRENT_TIMESTAMP),
 ('3','Kupovina namirnica',-120,'2','6aea', CURRENT_TIMESTAMP),
 ('4','Školski pribor',-90,'3','fg12', CURRENT_TIMESTAMP),
 ('5','Uplata sa deviznog računa',500,'4','6aea', CURRENT_TIMESTAMP),
 ('6','Račun za struju',-90,'5','d504', CURRENT_TIMESTAMP),
 ('wkid75j','Kurs',-17,'3','fg12', CURRENT_TIMESTAMP),
 ('47m75md','Plata januar',1000,'1','fg12', CURRENT_TIMESTAMP)
ON DUPLICATE KEY UPDATE amount=VALUES(amount);

ALTER TABLE user_roles
  ADD UNIQUE KEY uq_user_roles_user_role (user_id, role_id);
