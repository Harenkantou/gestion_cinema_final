-- =====================================
-- SCRIPT AMÉLIORÉ POUR GESTION DE CINÉMA
-- Structure uniquement (sans insertions de données)
-- Avec flexibilité pour nouvelles règles et fonctionnalités
-- =====================================

-- =====================================
-- 1. SUPPRESSION DES ANCIENNES TABLES (optionnel)
-- =====================================
DROP TABLE IF EXISTS billet CASCADE;
DROP TABLE IF EXISTS seance CASCADE;
DROP TABLE IF EXISTS place CASCADE;
DROP TABLE IF EXISTS type_place CASCADE;
DROP TABLE IF EXISTS remises CASCADE;
DROP TABLE IF EXISTS prix_base CASCADE;
DROP TABLE IF EXISTS categories_age CASCADE;
DROP TABLE IF EXISTS film CASCADE;
DROP TABLE IF EXISTS genre CASCADE;
DROP TABLE IF EXISTS client CASCADE;
DROP TABLE IF EXISTS salle CASCADE;

-- =====================================
-- 2. CRÉATION DES TABLES AMÉLIORÉES
-- =====================================

-- Table: SALLE
CREATE TABLE salle (
    id_salle   SERIAL PRIMARY KEY,
    nom_salle  VARCHAR(50) NOT NULL,
    capacite   INTEGER NOT NULL,
    statut     BOOLEAN DEFAULT TRUE,  -- TRUE = disponible, FALSE = indisponible
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: GENRE
CREATE TABLE genre (
    id_genre SERIAL PRIMARY KEY,
    nom_genre VARCHAR(50) NOT NULL UNIQUE,
    description TEXT
);

-- Table: FILM
CREATE TABLE film (
    id_film        SERIAL PRIMARY KEY,
    titre          VARCHAR(150) NOT NULL,
    description_film TEXT,
    duree_minutes  INTEGER NOT NULL,
    id_genre       INTEGER REFERENCES genre(id_genre),
    date_sortie    DATE,
    image          VARCHAR(255),
    statut         VARCHAR(20) DEFAULT 'ACTIF' CHECK (statut IN ('ACTIF','INACTIF')),
    created_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: SEANCEFD
CREATE TABLE seance (
    id_seance   SERIAL PRIMARY KEY,
    id_film     INTEGER NOT NULL REFERENCES film(id_film),
    id_salle    INTEGER NOT NULL REFERENCES salle(id_salle),
    date_seance DATE NOT NULL,
    heure_debut TIME NOT NULL,
    statut      BOOLEAN DEFAULT TRUE,
    created_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (id_salle, date_seance, heure_debut)
);

-- Table: CLIENT
CREATE TABLE client (
    id_client SERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE,
    motdepasse VARCHAR(100),
    telephone VARCHAR(20)
);

-- Table: TYPE_PLACE
CREATE TABLE type_place (
    id_type_place SERIAL PRIMARY KEY,
    libelle VARCHAR(50) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: CATEGORIES_AGE
CREATE TABLE categories_age (
    id_categorie_age SERIAL PRIMARY KEY,
    libelle VARCHAR(50) NOT NULL UNIQUE,  -- e.g., 'Enfant', 'Ado', 'Adulte'
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: PRIX_BASE
CREATE TABLE prix_base (
    id_prix_base SERIAL PRIMARY KEY,
    id_type_place INTEGER NOT NULL REFERENCES type_place(id_type_place),
    id_categorie_age INTEGER NOT NULL REFERENCES categories_age(id_categorie_age),
    prix NUMERIC(10,2) NOT NULL CHECK (prix >= 0),
    UNIQUE (id_type_place, id_categorie_age),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: REMISES
CREATE TABLE remises (
    id_remise SERIAL PRIMARY KEY,
    id_categorie_age INTEGER REFERENCES categories_age(id_categorie_age),
    id_type_place INTEGER REFERENCES type_place(id_type_place),  -- NULL pour remise générale
    type_remise VARCHAR(20) CHECK (type_remise IN ('pourcentage', 'montant')),
    valeur NUMERIC(10,2) NOT NULL CHECK (valeur >= 0),
    active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: PLACE
CREATE TABLE place (
    id_place SERIAL PRIMARY KEY,
    rangee VARCHAR(5) NOT NULL,
    numero INTEGER NOT NULL,
    id_salle INTEGER NOT NULL,
    id_type_place INTEGER NOT NULL,
    CONSTRAINT fk_place_salle FOREIGN KEY (id_salle) REFERENCES salle (id_salle),
    CONSTRAINT fk_place_type FOREIGN KEY (id_type_place) REFERENCES type_place (id_type_place),
    CONSTRAINT uq_place_salle UNIQUE (id_salle, rangee, numero)
);

-- Table: BILLET
CREATE TABLE billet (
    id_billet SERIAL PRIMARY KEY,
    date_achat TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    id_client INTEGER NOT NULL DEFAULT 1,
    id_seance INTEGER NOT NULL,
    id_place INTEGER NOT NULL,
    id_categorie_age INTEGER NOT NULL,
    prix NUMERIC(8, 2) NOT NULL,
    CONSTRAINT fk_billet_client FOREIGN KEY (id_client) REFERENCES client (id_client),
    CONSTRAINT fk_billet_seance FOREIGN KEY (id_seance) REFERENCES seance (id_seance),
    CONSTRAINT fk_billet_place FOREIGN KEY (id_place) REFERENCES place (id_place),
    CONSTRAINT fk_billet_categorie FOREIGN KEY (id_categorie_age) REFERENCES categories_age (id_categorie_age),
    CONSTRAINT uq_billet_place_seance UNIQUE (id_seance, id_place)
);

-- Index pour performance
CREATE INDEX idx_seance_date ON seance(date_seance);
CREATE INDEX idx_billet_seance ON billet(id_seance);
CREATE INDEX idx_place_salle ON place(id_salle);

-- =====================================
-- 3. FONCTIONS POUR CALCULS DYNAMIQUES
-- =====================================

-- Fonction pour calculer le prix d'un billet (avec remises)
CREATE OR REPLACE FUNCTION calcul_prix_billet(
    p_id_type_place INTEGER,
    p_id_categorie_age INTEGER
) RETURNS NUMERIC AS $$
DECLARE
    prix_base_val NUMERIC;
    remise_val NUMERIC := 0;
BEGIN
    -- Récupérer le prix de base
    SELECT prix INTO prix_base_val
    FROM prix_base
    WHERE id_type_place = p_id_type_place AND id_categorie_age = p_id_categorie_age;
    
    IF prix_base_val IS NULL THEN
        RAISE EXCEPTION 'Prix de base non trouvé pour type_place % et categorie_age %', p_id_type_place, p_id_categorie_age;
    END IF;
    
    -- Appliquer remise si active
    SELECT CASE 
        WHEN type_remise = 'pourcentage' THEN prix_base_val * (valeur / 100)
        ELSE valeur 
    END INTO remise_val
    FROM remises
    WHERE (id_categorie_age = p_id_categorie_age OR id_categorie_age IS NULL)
      AND (id_type_place = p_id_type_place OR id_type_place IS NULL)
      AND active = TRUE
    LIMIT 1;
    
    RETURN GREATEST(prix_base_val - remise_val, 0);
END;
$$ LANGUAGE plpgsql;

-- Fonction pour revenu maximum d'une salle (somme des prix adultes pour toutes les places)
CREATE OR REPLACE FUNCTION revenu_max_salle(p_id_salle INTEGER) RETURNS NUMERIC AS $$
DECLARE
    id_adulte INTEGER;
BEGIN
    SELECT id_categorie_age INTO id_adulte FROM categories_age WHERE libelle = 'Adulte';
    RETURN COALESCE((
        SELECT SUM(calcul_prix_billet(p.id_type_place, id_adulte))
        FROM place p
        WHERE p.id_salle = p_id_salle
    ), 0);
END;
$$ LANGUAGE plpgsql;

-- =====================================
-- 4. VUES ET REQUÊTES
-- =====================================

-- Vue pour résumé des salles avec revenu max
CREATE VIEW v_resume_salles AS
SELECT 
    s.nom_salle,
    s.capacite,
    COUNT(p.id_place) AS places_configurees,
    revenu_max_salle(s.id_salle) AS revenu_max
FROM salle s
LEFT JOIN place p ON s.id_salle = p.id_salle
GROUP BY s.id_salle, s.nom_salle, s.capacite;

-- Exemple de requête pour calculer le CA d'une séance (remplacez 1 par l'ID réel)
-- SELECT SUM(prix) AS ca FROM billet WHERE id_seance = 1;

-- Affichage du résumé des salles
SELECT * FROM v_resume_salles;

--CA 
-- =====================================
-- AMÉLIORATION POUR FONCTIONNALITÉ PUBS
-- =====================================

-- Table: SOCIETES_PUB (nouveau)
CREATE TABLE societes_pub (
    id_societe_pub SERIAL PRIMARY KEY,
    nom_societe VARCHAR(100) NOT NULL UNIQUE,
    contact_email VARCHAR(150),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: PUBLICITES (nouveau)
CREATE TABLE publicites (
    id_publicite SERIAL PRIMARY KEY,
    id_societe_pub INTEGER NOT NULL REFERENCES societes_pub(id_societe_pub),
    titre VARCHAR(150) NOT NULL,
    duree_secondes INTEGER,  -- Optionnel, pour flexibilité future
    statut VARCHAR(20) DEFAULT 'ACTIF' CHECK (statut IN ('ACTIF','INACTIF')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: COUT_PUB (nouveau - pour gérer les coûts dynamiquement)
CREATE TABLE cout_pub (
    id_cout_pub SERIAL PRIMARY KEY,
    id_publicite INTEGER REFERENCES publicites(id_publicite),
    cout_par_diffusion NUMERIC(10,2) NOT NULL DEFAULT 200000 CHECK (cout_par_diffusion >= 0),  -- 200 000 Ar par défaut
    date_debut DATE NOT NULL,  -- Pour historique si coût change
    date_fin DATE,  -- NULL si actuel
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: DIFFUSIONS_PUB (nouveau - liaison avec séances)
CREATE TABLE diffusions_pub (
    id_diffusion_pub SERIAL PRIMARY KEY,
    id_publicite INTEGER NOT NULL REFERENCES publicites(id_publicite),
    id_seance INTEGER NOT NULL REFERENCES seance(id_seance),
    date_diffusion TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,  -- Date/heure réelle de diffusion
    cout_applique NUMERIC(10,2) NOT NULL,  -- Coût appliqué (calculé à l'insertion)
    UNIQUE (id_publicite, id_seance),  -- Une pub par séance max
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Index pour performance
CREATE INDEX idx_diffusions_pub_date ON diffusions_pub(date_diffusion);
CREATE INDEX idx_diffusions_pub_seance ON diffusions_pub(id_seance);

-- =====================================
-- FONCTIONS POUR CALCULS
-- =====================================

-- Fonction pour obtenir le coût actuel d'une pub
CREATE OR REPLACE FUNCTION get_cout_pub(p_id_publicite INTEGER, p_date DATE DEFAULT CURRENT_DATE) RETURNS NUMERIC AS $$
BEGIN
    RETURN COALESCE((
        SELECT cout_par_diffusion
        FROM cout_pub
        WHERE id_publicite = p_id_publicite
          AND date_debut <= p_date
          AND (date_fin IS NULL OR date_fin >= p_date)
        ORDER BY date_debut DESC
        LIMIT 1
    ), 200000);  -- Défaut si pas trouvé
END;
$$ LANGUAGE plpgsql;

-- Fonction pour calculer le CA des pubs par mois
CREATE OR REPLACE FUNCTION calcul_ca_pub_mois(p_annee INTEGER, p_mois INTEGER) RETURNS NUMERIC AS $$
BEGIN
    RETURN COALESCE((
        SELECT SUM(cout_applique)
        FROM diffusions_pub
        WHERE EXTRACT(YEAR FROM date_diffusion) = p_annee
          AND EXTRACT(MONTH FROM date_diffusion) = p_mois
    ), 0);
END;
$$ LANGUAGE plpgsql;

-- =====================================
-- VUES
-- =====================================

-- Vue pour CA des pubs par mois et société
CREATE VIEW v_ca_pub_mensuel AS
SELECT 
    sp.nom_societe,
    EXTRACT(YEAR FROM dp.date_diffusion) AS annee,
    EXTRACT(MONTH FROM dp.date_diffusion) AS mois,
    COUNT(dp.id_diffusion_pub) AS nb_diffusions,
    SUM(dp.cout_applique) AS ca_total
FROM diffusions_pub dp
JOIN publicites p ON dp.id_publicite = p.id_publicite
JOIN societes_pub sp ON p.id_societe_pub = sp.id_societe_pub
GROUP BY sp.nom_societe, EXTRACT(YEAR FROM dp.date_diffusion), EXTRACT(MONTH FROM dp.date_diffusion)
ORDER BY annee DESC, mois DESC, nom_societe;

-- =====================================
-- EXEMPLES D'INSERTIONS (pour Décembre 2025)
-- =====================================
-- (À exécuter manuellement ou via app)

-- Sociétés
INSERT INTO societes_pub (nom_societe) VALUES ('Vaniala'), ('Lewis');

-- Publicités (exemples)
INSERT INTO publicites (id_societe_pub, titre) VALUES
(1, 'Pub Vaniala 1'),  -- Pour Vaniala
(2, 'Pub Lewis 1');    -- Pour Lewis

-- Coûts (défaut 200 000 Ar)
INSERT INTO cout_pub (id_publicite, cout_par_diffusion, date_debut) VALUES
(1, 200000, '2025-12-01'),
(2, 200000, '2025-12-01');

-- Diffusions (20 pour Vaniala, 10 pour Lewis en Décembre 2025)
-- Supposons des séances existantes ; ajustez les IDs
INSERT INTO diffusions_pub (id_publicite, id_seance, date_diffusion, cout_applique) VALUES
-- 20 pour Vaniala (répétez pour chaque séance)
(1, 1, '2025-12-01 10:00:00', get_cout_pub(1, '2025-12-01')),
(1, 2, '2025-12-02 10:00:00', get_cout_pub(1, '2025-12-02')),
-- ... répétez 18 fois pour atteindre 20
-- 10 pour Lewis
(2, 3, '2025-12-01 14:00:00', get_cout_pub(2, '2025-12-01')),
(2, 4, '2025-12-02 14:00:00', get_cout_pub(2, '2025-12-02')),
-- ... répétez 8 fois pour atteindre 10
;

-- =====================================
-- REQUÊTES D'EXEMPLE
-- =====================================

-- Calcul CA pour Décembre 2025
SELECT calcul_ca_pub_mois(2025, 12) AS ca_decembre_2025;

-- Affichage du résumé mensuel
SELECT * FROM v_ca_pub_mensuel WHERE annee = 2025 AND mois = 12;

--ALEA J4 :Paiement + Reste à payer
-- =====================================
-- AMÉLIORATION POUR PAIEMENTS ET RESTE À PAYER
-- =====================================

-- Table: PAIEMENTS_PUB (nouveau)
CREATE TABLE paiements_pub (
    id_paiement_pub SERIAL PRIMARY KEY,
    id_societe_pub INTEGER NOT NULL REFERENCES societes_pub(id_societe_pub),
    montant_paye NUMERIC(10,2) NOT NULL CHECK (montant_paye >= 0),
    date_paiement DATE NOT NULL,
    description TEXT,  -- Optionnel, e.g., "Paiement partiel"
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Index pour performance
CREATE INDEX idx_paiements_pub_date ON paiements_pub(date_paiement);
CREATE INDEX idx_paiements_pub_societe ON paiements_pub(id_societe_pub);

-- =====================================
-- FONCTIONS POUR CALCULS
-- =====================================

-- Fonction pour calculer le total des coûts des pubs diffusées par société
CREATE OR REPLACE FUNCTION total_couts_pub(p_id_societe_pub INTEGER) RETURNS NUMERIC AS $$
BEGIN
    RETURN COALESCE((
        SELECT SUM(dp.cout_applique)
        FROM diffusions_pub dp
        JOIN publicites p ON dp.id_publicite = p.id_publicite
        WHERE p.id_societe_pub = p_id_societe_pub
    ), 0);
END;
$$ LANGUAGE plpgsql;

-- Fonction pour calculer le total des paiements par société
CREATE OR REPLACE FUNCTION total_paiements_pub(p_id_societe_pub INTEGER) RETURNS NUMERIC AS $$
BEGIN
    RETURN COALESCE((
        SELECT SUM(montant_paye)
        FROM paiements_pub
        WHERE id_societe_pub = p_id_societe_pub
    ), 0);
END;
$$ LANGUAGE plpgsql;

-- Fonction pour calculer le reste à payer par société
CREATE OR REPLACE FUNCTION calcul_reste_a_payer(p_id_societe_pub INTEGER) RETURNS NUMERIC AS $$
BEGIN
    RETURN GREATEST(total_couts_pub(p_id_societe_pub) - total_paiements_pub(p_id_societe_pub), 0);
END;
$$ LANGUAGE plpgsql;

-- =====================================
-- VUES
-- =====================================

-- Vue pour liste des paiements et reste à payer par société
CREATE VIEW v_paiements_et_reste AS
SELECT 
    sp.nom_societe,
    pp.date_paiement,
    pp.montant_paye,
    pp.description,
    total_couts_pub(sp.id_societe_pub) AS total_couts,
    total_paiements_pub(sp.id_societe_pub) AS total_paiements,
    calcul_reste_a_payer(sp.id_societe_pub) AS reste_a_payer
FROM societes_pub sp
LEFT JOIN paiements_pub pp ON sp.id_societe_pub = pp.id_societe_pub
ORDER BY sp.nom_societe, pp.date_paiement DESC;

-- =====================================
-- EXEMPLES D'INSERTIONS (pour Vaniala)
-- =====================================
-- (À exécuter manuellement ou via app)

-- Paiement de Vaniala le 15 Décembre
INSERT INTO paiements_pub (id_societe_pub, montant_paye, date_paiement, description) VALUES
((SELECT id_societe_pub FROM societes_pub WHERE nom_societe = 'Vaniala'), 1000000, '2025-12-15', 'Paiement initial');

-- =====================================
-- REQUÊTES D'EXEMPLE
-- =====================================

-- Liste des paiements pour Vaniala
SELECT * FROM v_paiements_et_reste WHERE nom_societe = 'Vaniala';

-- Calcul du reste à payer pour Vaniala
SELECT calcul_reste_a_payer((SELECT id_societe_pub FROM societes_pub WHERE nom_societe = 'Vaniala')) AS reste_vaniala;

-- Liste complète des paiements et restes pour toutes les sociétés
SELECT * FROM v_paiements_et_reste;