package com.example.cinema.service;

import com.example.cinema.model.PaiementPub;
import com.example.cinema.model.SocietePub;
import com.example.cinema.repository.PaiementPubRepository;
import com.example.cinema.repository.SocietePubRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class PaiementService {

    @Autowired
    private PaiementPubRepository paiementPubRepository;

    @Autowired
    private SocietePubRepository societePubRepository;

    /**
     * Sauvegarder un montant payé dans la base de données
     * @param montantPaye Le montant payé
     * @param idSocietePub ID de la société (optionnel, peut être null pour paiement global)
     * @param description Description du paiement
     * @return Le paiement créé
     */
    public PaiementPub enregistrerPaiement(BigDecimal montantPaye, Long idSocietePub, String description) {
        PaiementPub paiement = new PaiementPub();
        
        if (idSocietePub != null) {
            SocietePub societe = societePubRepository.findById(idSocietePub).orElse(null);
            paiement.setSocietePub(societe);
        }
        
        paiement.setMontantPaye(montantPaye);
        paiement.setDatePaiement(LocalDate.now());
        paiement.setDescription(description);
        
        return paiementPubRepository.save(paiement);
    }

    /**
     * Obtenir le montant total payé GLOBAL (toutes sociétés)
     */
    public BigDecimal getMontantTotalPayeGlobal() {
        return paiementPubRepository.getTotalPaiementsGlobal();
    }

    /**
     * Obtenir le total des coûts de diffusions GLOBAL
     */
    public BigDecimal getTotalCoutsPublicitesGlobal() {
        return paiementPubRepository.getTotalCoutsGlobal();
    }

    /**
     * Obtenir le reste à payer GLOBAL
     * Formule: Total coûts publicités - Montant payé global
     */
    public BigDecimal getResteAPaerGlobal() {
        BigDecimal totalPublicites = paiementPubRepository.getTotalCoutsPublicitesGlobal();
        BigDecimal montantPaye = paiementPubRepository.getTotalPaiementsGlobal();
        return totalPublicites.subtract(montantPaye);
    }

    /**
     * Obtenir le montant payé pour une société spécifique
     */
    public BigDecimal getMontantPayeBySociete(Long idSocietePub) {
        return paiementPubRepository.totalPaiementsBySociete(idSocietePub);
    }

    /**
     * Obtenir le reste à payer pour une société spécifique
     */
    public BigDecimal getResteAPaerBySociete(Long idSocietePub) {
        return paiementPubRepository.resteAPayer(idSocietePub);
    }
}
