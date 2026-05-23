-- =====================================
-- INSERTION DONNÉES DE TEST - PAIEMENTS
-- =====================================

-- Vérifier si les sociétés existent
SELECT * FROM societes_pub;

-- Insérer Vaniala et Lewis si nécessaire
INSERT INTO societes_pub (nom_societe, contact_email) 
VALUES ('Vaniala', 'contact@vaniala.mg'), ('Lewis', 'contact@lewis.mg')
ON CONFLICT DO NOTHING;

-- Ajouter le paiement de Vaniala du 15 Décembre 2025
INSERT INTO paiements_pub (id_societe_pub, montant_paye, date_paiement, description)
VALUES (
    (SELECT id_societe_pub FROM societes_pub WHERE nom_societe = 'Vaniala'),
    1000000,
    '2025-12-15',
    'Paiement partiel'
);

-- Vérifier les paiements insérés
SELECT 
    sp.nom_societe,
    pp.date_paiement,
    pp.montant_paye,
    pp.description
FROM paiements_pub pp
JOIN societes_pub sp ON pp.id_societe_pub = sp.id_societe_pub
ORDER BY sp.nom_societe, pp.date_paiement DESC;
