-- =====================================
-- SCRIPT COMPLET D'INSERTION DES DONNeES
-- Pour base cinema + pubs
-- =====================================

-- =====================================
-- 1. GENRES ET FILMS
-- =====================================
INSERT INTO genre (nom_genre, description) VALUES
('Action', 'Films avec beaucoup d''action'),
('Science-Fiction', 'Films bases sur la science ou le futur');

INSERT INTO film (titre, description_film, duree_minutes, id_genre, date_sortie, statut) VALUES
('Avatar', 'Un ex-Marine sur Pandora.', 162, 2, '2009-12-18', 'ACTIF'),
('Avengers', 'Super-heros se reunissent.', 181, 1, '2019-04-24', 'ACTIF');

--J5:
INSERT INTO film (titre, description_film, duree_minutes, id_genre, date_sortie, statut) VALUES
('Avengers', 'Super-heros se reunissent.', 181, 1, '2019-04-24', 'ACTIF');
-- =====================================
-- 2. SALLES ET PLACES
-- =====================================
INSERT INTO salle (nom_salle, capacite, statut) VALUES
('Salle A', 100, TRUE),
('Salle B', 80, TRUE);

-- Places pour Salle A (50 Standard, 30 Premium, 20 VIP)
-- Note : Repetez les insertions pour atteindre 100 places ; ici, exemples pour chaque type
INSERT INTO place (rangee, numero, id_salle, id_type_place) VALUES
-- Standard (id_type_place=1) : 50 places (A1 à J5)
('A', 1, 1, 1), ('A', 2, 1, 1), ('A', 3, 1, 1), ('A', 4, 1, 1), ('A', 5, 1, 1),
('B', 1, 1, 1), ('B', 2, 1, 1), ('B', 3, 1, 1), ('B', 4, 1, 1), ('B', 5, 1, 1),
('C', 1, 1, 1), ('C', 2, 1, 1), ('C', 3, 1, 1), ('C', 4, 1, 1), ('C', 5, 1, 1),
('D', 1, 1, 1), ('D', 2, 1, 1), ('D', 3, 1, 1), ('D', 4, 1, 1), ('D', 5, 1, 1),
('E', 1, 1, 1), ('E', 2, 1, 1), ('E', 3, 1, 1), ('E', 4, 1, 1), ('E', 5, 1, 1),
('F', 1, 1, 1), ('F', 2, 1, 1), ('F', 3, 1, 1), ('F', 4, 1, 1), ('F', 5, 1, 1),
('G', 1, 1, 1), ('G', 2, 1, 1), ('G', 3, 1, 1), ('G', 4, 1, 1), ('G', 5, 1, 1),
('H', 1, 1, 1), ('H', 2, 1, 1), ('H', 3, 1, 1), ('H', 4, 1, 1), ('H', 5, 1, 1),
('I', 1, 1, 1), ('I', 2, 1, 1), ('I', 3, 1, 1), ('I', 4, 1, 1), ('I', 5, 1, 1),
('J', 1, 1, 1), ('J', 2, 1, 1), ('J', 3, 1, 1), ('J', 4, 1, 1), ('J', 5, 1, 1),
-- Premium (id_type_place=2) : 30 places (K1 à P5)
('K', 1, 1, 2), ('K', 2, 1, 2), ('K', 3, 1, 2), ('K', 4, 1, 2), ('K', 5, 1, 2),
('L', 1, 1, 2), ('L', 2, 1, 2), ('L', 3, 1, 2), ('L', 4, 1, 2), ('L', 5, 1, 2),
('M', 1, 1, 2), ('M', 2, 1, 2), ('M', 3, 1, 2), ('M', 4, 1, 2), ('M', 5, 1, 2),
('N', 1, 1, 2), ('N', 2, 1, 2), ('N', 3, 1, 2), ('N', 4, 1, 2), ('N', 5, 1, 2),
('O', 1, 1, 2), ('O', 2, 1, 2), ('O', 3, 1, 2), ('O', 4, 1, 2), ('O', 5, 1, 2),
('P', 1, 1, 2), ('P', 2, 1, 2), ('P', 3, 1, 2), ('P', 4, 1, 2), ('P', 5, 1, 2),
-- VIP (id_type_place=3) : 20 places (V1 à V20)
('V', 1, 1, 3), ('V', 2, 1, 3), ('V', 3, 1, 3), ('V', 4, 1, 3), ('V', 5, 1, 3),
('V', 6, 1, 3), ('V', 7, 1, 3), ('V', 8, 1, 3), ('V', 9, 1, 3), ('V', 10, 1, 3),
('V', 11, 1, 3), ('V', 12, 1, 3), ('V', 13, 1, 3), ('V', 14, 1, 3), ('V', 15, 1, 3),
('V', 16, 1, 3), ('V', 17, 1, 3), ('V', 18, 1, 3), ('V', 19, 1, 3), ('V', 20, 1, 3);

-- Places pour Salle B (40 Standard, 20 Premium, 20 VIP)
INSERT INTO place (rangee, numero, id_salle, id_type_place) VALUES
-- Standard : 40 places (A1 à H5)
('A', 1, 2, 1), ('A', 2, 2, 1), ('A', 3, 2, 1), ('A', 4, 2, 1), ('A', 5, 2, 1),
('B', 1, 2, 1), ('B', 2, 2, 1), ('B', 3, 2, 1), ('B', 4, 2, 1), ('B', 5, 2, 1),
('C', 1, 2, 1), ('C', 2, 2, 1), ('C', 3, 2, 1), ('C', 4, 2, 1), ('C', 5, 2, 1),
('D', 1, 2, 1), ('D', 2, 2, 1), ('D', 3, 2, 1), ('D', 4, 2, 1), ('D', 5, 2, 1),
('E', 1, 2, 1), ('E', 2, 2, 1), ('E', 3, 2, 1), ('E', 4, 2, 1), ('E', 5, 2, 1),
('F', 1, 2, 1), ('F', 2, 2, 1), ('F', 3, 2, 1), ('F', 4, 2, 1), ('F', 5, 2, 1),
('G', 1, 2, 1), ('G', 2, 2, 1), ('G', 3, 2, 1), ('G', 4, 2, 1), ('G', 5, 2, 1),
('H', 1, 2, 1), ('H', 2, 2, 1), ('H', 3, 2, 1), ('H', 4, 2, 1), ('H', 5, 2, 1),
-- Premium : 20 places (I1 à L5)
('I', 1, 2, 2), ('I', 2, 2, 2), ('I', 3, 2, 2), ('I', 4, 2, 2), ('I', 5, 2, 2),
('J', 1, 2, 2), ('J', 2, 2, 2), ('J', 3, 2, 2), ('J', 4, 2, 2), ('J', 5, 2, 2),
('K', 1, 2, 2), ('K', 2, 2, 2), ('K', 3, 2, 2), ('K', 4, 2, 2), ('K', 5, 2, 2),
('L', 1, 2, 2), ('L', 2, 2, 2), ('L', 3, 2, 2), ('L', 4, 2, 2), ('L', 5, 2, 2),
-- VIP : 20 places (V1 à V20)
('V', 1, 2, 3), ('V', 2, 2, 3), ('V', 3, 2, 3), ('V', 4, 2, 3), ('V', 5, 2, 3),
('V', 6, 2, 3), ('V', 7, 2, 3), ('V', 8, 2, 3), ('V', 9, 2, 3), ('V', 10, 2, 3),
('V', 11, 2, 3), ('V', 12, 2, 3), ('V', 13, 2, 3), ('V', 14, 2, 3), ('V', 15, 2, 3),
('V', 16, 2, 3), ('V', 17, 2, 3), ('V', 18, 2, 3), ('V', 19, 2, 3), ('V', 20, 2, 3);

-- =====================================
-- 3. CATeGORIES D'ÂGE, TYPES DE PLACES, PRIX_BASE, REMISES
-- =====================================
INSERT INTO categories_age (libelle) VALUES ('Enfant'), ('Ado'), ('Adulte');

INSERT INTO type_place (libelle) VALUES ('Standard'), ('Premium'), ('VIP');

-- Prix de base (base sur alea J2 et tableau : enfant 50% de adulte)
INSERT INTO prix_base (id_type_place, id_categorie_age, prix) VALUES
(1, 3, 30000), (1, 1, 15000), (1, 2, 20000),  -- Standard : Adulte 30k, Enfant 15k, Ado 20k
(2, 3, 40000), (2, 1, 20000), (2, 2, 30000),  -- Premium : Adulte 40k, Enfant 20k, Ado 30k
(3, 3, 50000), (3, 1, 25000), (3, 2, 45000);  -- VIP : Adulte 50k, Enfant 25k, Ado 45k

-- Remises (e.g., enfant 50% moins cher, general)
INSERT INTO remises (id_categorie_age, type_remise, valeur) VALUES
(1, 'pourcentage', 50);  -- 50% pour enfants

-- =====================================
-- 4. CLIENTS
-- =====================================
INSERT INTO client (nom, prenom, email, telephone) VALUES
('Dupont', 'Jean', 'jean@example.com', '0612345678'),
('Martin', 'Claire', 'claire@example.com', '0623456789');

-- =====================================
-- 5. SeANCES (30 seances en Decembre 2025 pour couvrir les diffusions pubs)
-- =====================================
INSERT INTO seance (id_film, id_salle, date_seance, heure_debut, statut) VALUES
-- Salle A, Avatar
(1, 1, '2025-12-01', '10:00', TRUE),
(1, 1, '2025-12-02', '10:00', TRUE),
(1, 1, '2025-12-03', '10:00', TRUE),
-- Salle B, Avengers
(2, 2, '2025-12-01', '14:00', TRUE),
(2, 2, '2025-12-02', '14:00', TRUE);
 --J5:
INSERT INTO seance (id_film, id_salle, date_seance, heure_debut, statut) VALUES
(3, 1, '2026-01-21', '10:00', TRUE),
(3, 1, '2026-01-21', '15:00', TRUE);

-- Ajouter société Socobis
INSERT INTO societes_pub (nom_societe, contact_email) VALUES
('Socobis', 'contact@socobis.mg');

INSERT INTO publicites (id_societe_pub, titre, duree_secondes, statut) VALUES
(3, 'Pub Socobis - Produit C', 40, 'ACTIF');

-- Coût pour Socobis (200 000 Ar)
INSERT INTO cout_pub (id_publicite, cout_par_diffusion, date_debut) VALUES
(3, 200000, '2026-01-01');

-- Insérer les billets (adultes standard à 30 000 Ar)
-- Diffusion 1 (20 jan 10h, ID=6) : 40 billets
INSERT INTO billet (id_client, id_seance, id_place, id_categorie_age, prix) 
SELECT 1, 6, p.id_place, 3, 30000
FROM place p
WHERE p.id_salle = 1 AND p.id_type_place = 1  -- Standard
LIMIT 40;

-- Diffusion 2 (21 jan 10h, ID=7) : 30 billets
INSERT INTO billet (id_client, id_seance, id_place, id_categorie_age, prix) 
SELECT 1, 8, p.id_place, 3, 30000
FROM place p
WHERE p.id_salle = 1 AND p.id_type_place = 1
LIMIT 30;

-- Diffusion 3 (21 jan 15h, ID=8) : 50 billets
INSERT INTO billet (id_client, id_seance, id_place, id_categorie_age, prix) 
SELECT 1, 9, p.id_place, 3, 30000
FROM place p
WHERE p.id_salle = 1 AND p.id_type_place = 1
LIMIT 50;

INSERT INTO diffusions_pub (id_publicite, id_seance, date_diffusion, cout_applique) VALUES
(1, 6, '2026-01-20 10:00:00', 200000),  -- Vaniala
(2, 6, '2026-01-20 10:00:00', 200000);  -- Lewis

-- Diffusion 2 (21 jan 10h, ID=7) : 2 Vaniala + 1 Socobis
INSERT INTO diffusions_pub (id_publicite, id_seance, date_diffusion, cout_applique) VALUES
(1, 8, '2026-01-21 10:00:00', 200000),  -- Vaniala 1
(1, 8, '2026-01-21 10:00:00', 200000),  -- Vaniala 2
(3, 8, '2026-01-21 10:00:00', 200000);  -- Socobis
-- =====================================
-- 6. BILLETS (exemples pour une seance, prix calcules)
-- =====================================
-- Pour seance 1 (Avatar, Salle A), quelques billets
INSERT INTO billet (id_client, id_seance, id_place, id_categorie_age, prix) VALUES
(1, 1, (SELECT id_place FROM place WHERE id_salle = 1 AND id_type_place = 1 LIMIT 1), 3, 30000),  -- Adulte Standard
(1, 1, (SELECT id_place FROM place WHERE id_salle = 1 AND id_type_place = 2 LIMIT 1), 1, 20000), -- Enfant Premium (avec remise)
(2, 1, (SELECT id_place FROM place WHERE id_salle = 1 AND id_type_place = 3 LIMIT 1), 2, 45000); -- Ado VIP

-- =====================================
-- 7. SOCIeTeS PUBS, PUBLICITeS, COÛTS
-- =====================================
INSERT INTO societes_pub (nom_societe, contact_email) VALUES
('Vaniala', 'contact@vaniala.mg'),
('Lewis', 'contact@lewis.mg');

INSERT INTO publicites (id_societe_pub, titre, duree_secondes, statut) VALUES
(1, 'Pub Vaniala - Produit A', 30, 'ACTIF'),
(2, 'Pub Lewis - Service B', 45, 'ACTIF');

INSERT INTO cout_pub (id_publicite, cout_par_diffusion, date_debut) VALUES
(1, 200000, '2025-12-01'),
(2, 200000, '2025-12-01');

ALTER TABLE diffusions_pub DROP CONSTRAINT diffusions_pub_id_publicite_id_seance_key;
-- =====================================
-- INSERTIONS POUR DIFFUSIONS_PUB (MAINTENANT FONCTIONNELLES)
-- =====================================

-- Vaniala : 20 diffusions, réparties sur les 3 séances Avatar
INSERT INTO diffusions_pub (id_publicite, id_seance, date_diffusion, cout_applique) VALUES
-- Séance 1 (7 fois)
(1, 1, '2025-12-01 10:00:00', 200000),
(1, 1, '2025-12-01 10:00:00', 200000),
(1, 1, '2025-12-01 10:00:00', 200000),
(1, 1, '2025-12-01 10:00:00', 200000),
(1, 1, '2025-12-01 10:00:00', 200000),
(1, 1, '2025-12-01 10:00:00', 200000),
(1, 1, '2025-12-01 10:00:00', 200000),
-- Séance 2 (7 fois)
(1, 2, '2025-12-02 10:00:00', 200000),
(1, 2, '2025-12-02 10:00:00', 200000),
(1, 2, '2025-12-02 10:00:00', 200000),
(1, 2, '2025-12-02 10:00:00', 200000),
(1, 2, '2025-12-02 10:00:00', 200000),
(1, 2, '2025-12-02 10:00:00', 200000),
(1, 2, '2025-12-02 10:00:00', 200000),
-- Séance 3 (6 fois)
(1, 3, '2025-12-03 10:00:00', 200000),
(1, 3, '2025-12-03 10:00:00', 200000),
(1, 3, '2025-12-03 10:00:00', 200000),
(1, 3, '2025-12-03 10:00:00', 200000),
(1, 3, '2025-12-03 10:00:00', 200000),
(1, 3, '2025-12-03 10:00:00', 200000);

-- Lewis : 10 diffusions, réparties sur les 2 séances Avengers
INSERT INTO diffusions_pub (id_publicite, id_seance, date_diffusion, cout_applique) VALUES
-- Séance 4 (5 fois)
(2, 4, '2025-12-01 14:00:00', 200000),
(2, 4, '2025-12-01 14:00:00', 200000),
(2, 4, '2025-12-01 14:00:00', 200000),
(2, 4, '2025-12-01 14:00:00', 200000),
(2, 4, '2025-12-01 14:00:00', 200000),
-- Séance 5 (5 fois)
(2, 5, '2025-12-02 14:00:00', 200000),
(2, 5, '2025-12-02 14:00:00', 200000),
(2, 5, '2025-12-02 14:00:00', 200000),
(2, 5, '2025-12-02 14:00:00', 200000),
(2, 5, '2025-12-02 14:00:00', 200000);

UPDATE client
SET motdepasse = 'pwd123'
WHERE id_client = 1;

UPDATE client
SET motdepasse = 'pwd456'
WHERE id_client = 2;