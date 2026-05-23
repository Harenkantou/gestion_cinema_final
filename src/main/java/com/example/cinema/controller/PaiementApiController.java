package com.example.cinema.controller;

import com.example.cinema.dto.PaiementDTO;
import com.example.cinema.model.PaiementPub;
import com.example.cinema.service.PaiementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/paiements")
public class PaiementApiController {

    @Autowired
    private PaiementService paiementService;

    /**
     * Enregistrer un paiement pour une société
     * POST /api/paiements/enregistrer
     * Body: {
     *   "idSocietePub": 1,
     *   "montantPaye": 500000,
     *   "description": "Paiement partiel"
     * }
     */
    @PostMapping("/enregistrer")
    public ResponseEntity<?> enregistrerPaiement(@RequestBody PaiementDTO paiementDTO) {
        try {
            PaiementPub paiement = paiementService.enregistrerPaiement(
                paiementDTO.getMontantPaye(),
                paiementDTO.getIdSocietePub(),
                paiementDTO.getDescription()
            );

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Paiement enregistré avec succès");
            response.put("idPaiement", paiement.getIdPaiementPub());
            response.put("montantPaye", paiement.getMontantPaye());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Erreur lors de l'enregistrement du paiement: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    /**
     * Obtenir le montant total payé GLOBAL
     * GET /api/paiements/montant-global
     */
    @GetMapping("/montant-global")
    public ResponseEntity<?> getMontantGlobal() {
        try {
            BigDecimal montantPaye = paiementService.getMontantTotalPayeGlobal();
            BigDecimal totalCoûts = paiementService.getTotalCoutsPublicitesGlobal();
            BigDecimal resteAPayer = paiementService.getResteAPaerGlobal();

            Map<String, Object> response = new HashMap<>();
            response.put("montantPayeGlobal", montantPaye);
            response.put("totalCoutsPublicites", totalCoûts);
            response.put("resteAPaerGlobal", resteAPayer);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Erreur: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    /**
     * Obtenir le montant payé pour une société spécifique
     * GET /api/paiements/societe/{idSocietePub}
     */
    @GetMapping("/societe/{idSocietePub}")
    public ResponseEntity<?> getMontantBySociete(@PathVariable Long idSocietePub) {
        try {
            BigDecimal montantPaye = paiementService.getMontantPayeBySociete(idSocietePub);
            BigDecimal resteAPayer = paiementService.getResteAPaerBySociete(idSocietePub);

            Map<String, Object> response = new HashMap<>();
            response.put("idSocietePub", idSocietePub);
            response.put("montantPaye", montantPaye);
            response.put("resteAPayer", resteAPayer);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "Erreur: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}
