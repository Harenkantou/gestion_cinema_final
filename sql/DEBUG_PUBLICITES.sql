-- =====================================
-- SCRIPT DE VÉRIFICATION ET DEBUG PUBLICITÉS
-- =====================================

-- Vérifier les données existantes
SELECT 'SOCIETES_PUB' as table_name, COUNT(*) as count FROM societes_pub
UNION
SELECT 'PUBLICITES', COUNT(*) FROM publicites
UNION
SELECT 'COUT_PUB', COUNT(*) FROM cout_pub
UNION
SELECT 'DIFFUSIONS_PUB', COUNT(*) FROM diffusions_pub
UNION
SELECT 'SEANCE', COUNT(*) FROM seance;

-- Voir toutes les sociétés
SELECT * FROM societes_pub;

-- Voir toutes les publicités
SELECT * FROM publicites;

-- Voir tous les coûts
SELECT * FROM cout_pub;

-- Voir toutes les diffusions
SELECT * FROM diffusions_pub;

-- Voir les séances
SELECT id_seance, id_film, id_salle, date_seance, heure_debut FROM seance LIMIT 10;

-- Calcul CA par mois - décembre 2025
SELECT 
    EXTRACT(YEAR FROM date_diffusion) as annee,
    EXTRACT(MONTH FROM date_diffusion) as mois,
    COUNT(*) as nb_diffusions,
    SUM(cout_applique) as ca_total
FROM diffusions_pub
WHERE EXTRACT(YEAR FROM date_diffusion) = 2025 
  AND EXTRACT(MONTH FROM date_diffusion) = 12
GROUP BY EXTRACT(YEAR FROM date_diffusion), EXTRACT(MONTH FROM date_diffusion);

-- CA par société - décembre 2025
SELECT 
    sp.nom_societe,
    COUNT(dp.id_diffusion_pub) as nb_diffusions,
    SUM(dp.cout_applique) as ca_total
FROM diffusions_pub dp
JOIN publicites p ON dp.id_publicite = p.id_publicite
JOIN societes_pub sp ON p.id_societe_pub = sp.id_societe_pub
WHERE EXTRACT(YEAR FROM dp.date_diffusion) = 2025 
  AND EXTRACT(MONTH FROM dp.date_diffusion) = 12
GROUP BY sp.nom_societe;
