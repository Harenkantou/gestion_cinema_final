-- =====================================
-- SCRIPT D'INSERTION - PAIEMENTS TOTAUX
-- =====================================
-- Note: Le montant payé GLOBAL est la somme de tous les paiements
-- peu importe quelle société a effectué le paiement
-- =====================================

-- Vérifier d'abord que les sociétés existent
-- SELECT id_societe_pub, nom_societe FROM societes_pub;

-- Insérer un paiement pour Vaniala (300 000 Ar)
-- Assurez-vous que 'Vaniala' existe dans societes_pub
INSERT INTO paiements_pub (id_societe_pub, montant_paye, date_paiement, description) 
SELECT sp.id_societe_pub, 300000, '2026-01-22', 'Paiement partiel Vaniala'
FROM societes_pub sp 
WHERE sp.nom_societe = 'Vaniala';

-- =====================================
-- VÉRIFICATION
-- =====================================

-- Afficher tous les paiements
SELECT 
    pp.id_paiement_pub,
    sp.nom_societe,
    pp.montant_paye,
    pp.date_paiement,
    pp.description,
    pp.created_at
FROM paiements_pub pp
LEFT JOIN societes_pub sp ON pp.id_societe_pub = sp.id_societe_pub
ORDER BY pp.date_paiement DESC;

-- ===== MONTANT PAYÉ GLOBAL (tous les paiements confondus) =====
SELECT SUM(montant_paye) AS montant_total_paye_global FROM paiements_pub;

-- ===== TOTAL PAYÉ PAR SOCIÉTÉ =====
SELECT 
    sp.nom_societe,
    SUM(pp.montant_paye) AS montant_paye,
    COUNT(pp.id_paiement_pub) AS nombre_paiements
FROM paiements_pub pp
JOIN societes_pub sp ON pp.id_societe_pub = sp.id_societe_pub
GROUP BY sp.id_societe_pub, sp.nom_societe
ORDER BY sp.nom_societe;
