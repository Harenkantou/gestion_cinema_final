package com.example.cinema.controller;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.cinema.dto.CADiffusionFilmDTO;
import com.example.cinema.repository.DiffusionPubRepository;
import com.example.cinema.repository.PaiementPubRepository;
import com.example.cinema.repository.SocietePubRepository;
import com.example.cinema.service.RevenuService;
import com.example.cinema.service.PaiementService;

@Controller
@RequestMapping("/rapports")
public class RapportsController {

    private final RevenuService revenuService;
    private final PaiementPubRepository paiementPubRepository;
    private final DiffusionPubRepository diffusionPubRepository;
    private final SocietePubRepository societePubRepository;
    private final PaiementService paiementService;

    public RapportsController(RevenuService revenuService, PaiementPubRepository paiementPubRepository,
                             DiffusionPubRepository diffusionPubRepository, SocietePubRepository societePubRepository,
                             PaiementService paiementService) {
        this.revenuService = revenuService;
        this.paiementPubRepository = paiementPubRepository;
        this.diffusionPubRepository = diffusionPubRepository;
        this.societePubRepository = societePubRepository;
        this.paiementService = paiementService;
    }

    /**
     * Affiche le rapport CA total par diffusion, organisé par film
     * Inclut les montants payés et le reste à payer par société
     */
    @GetMapping("/ca-total")
    public String afficherRapportCATotal(Model model) {
        try {
            // Récupérer le revenu total par diffusion, organisé par film
            Map<String, List<CADiffusionFilmDTO>> revenuParDiffusion = 
                revenuService.calculerRevenuTotalParDiffusionParFilm();
            
            // Récupérer le montant payé GLOBAL au début
            BigDecimal montantPayeGlobalBD = paiementService.getMontantTotalPayeGlobal();
            long montantPayeGlobalLong = montantPayeGlobalBD.longValue();
            
            // Créer une map avec les dates formatées pour éviter les erreurs de conversion
            Map<String, List<Map<String, Object>>> revenuFormatte = new HashMap<>();
            
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
            
            // Précalculer les sommes pour chaque film et globales
            Map<String, Map<String, Long>> sommesParFilm = new HashMap<>();
            long totalBilletsGlobal = 0;
            long totalPublicitesGlobal = 0;
            long totalCAGlobal = 0;
            int totalDiffusions = 0;
            
            for (String nomFilm : revenuParDiffusion.keySet()) {
                List<CADiffusionFilmDTO> diffusions = revenuParDiffusion.get(nomFilm);
                List<Map<String, Object>> diffusionsFormattees = new ArrayList<>();
                
                long montantBillets = 0;
                long montantPublicites = 0;
                
                for (CADiffusionFilmDTO ca : diffusions) {
                    Map<String, Object> caFormatte = new HashMap<>();
                    caFormatte.put("nomFilm", ca.getNomFilm());
                    caFormatte.put("dateDiffusion", ca.getDateDiffusion().format(dateFormatter));
                    caFormatte.put("heureDiffusion", ca.getHeureDiffusion().format(timeFormatter));
                    caFormatte.put("montantTickets", ca.getMontantTickets());
                    caFormatte.put("montantPublicites", ca.getMontantPublicites());
                    caFormatte.put("montantTotal", ca.getMontantTotal());
                    caFormatte.put("montantPayeTotal", montantPayeGlobalLong);
                    // Reste à payer = Montant Publicités (cette ligne) - Montant payé global
                    long resteAPayer = Math.max(0, ca.getMontantPublicites() - montantPayeGlobalLong);
                    caFormatte.put("resteAPayer", resteAPayer);
                    
                    diffusionsFormattees.add(caFormatte);
                    
                    montantBillets += ca.getMontantTickets();
                    montantPublicites += ca.getMontantPublicites();
                }
                
                revenuFormatte.put(nomFilm, diffusionsFormattees);
                
                long montantTotal = montantBillets + montantPublicites;
                
                Map<String, Long> sommes = new HashMap<>();
                sommes.put("billets", montantBillets);
                sommes.put("publicites", montantPublicites);
                sommes.put("total", montantTotal);
                sommes.put("nombreDiffusions", (long) diffusions.size());
                
                sommesParFilm.put(nomFilm, sommes);
                
                totalBilletsGlobal += montantBillets;
                totalPublicitesGlobal += montantPublicites;
                totalCAGlobal += montantTotal;
                totalDiffusions += diffusions.size();
            }
            
            // Calculer les paiements et reste à payer par société
            Map<String, Map<String, Object>> paiementsParSociete = new HashMap<>();
            
            societePubRepository.findAll().forEach(societe -> {
                BigDecimal montantTotal = diffusionPubRepository.totalCoutsBySociete(societe.getIdSocietePub());
                BigDecimal montantPaye = paiementPubRepository.totalPaiementsBySociete(societe.getIdSocietePub());
                BigDecimal resteAPayer = paiementPubRepository.resteAPayer(societe.getIdSocietePub());
                
                Map<String, Object> infos = new HashMap<>();
                infos.put("montantTotal", montantTotal.longValue());
                infos.put("montantPaye", montantPaye.longValue());
                infos.put("resteAPayer", Math.max(0, resteAPayer.longValue()));
                
                paiementsParSociete.put(societe.getNomSociete(), infos);
            });
            
            model.addAttribute("revenuParDiffusion", revenuFormatte);
            model.addAttribute("sommesParFilm", sommesParFilm);
            model.addAttribute("paiementsParSociete", paiementsParSociete);
            model.addAttribute("totalBilletsGlobal", totalBilletsGlobal);
            model.addAttribute("totalPublicitesGlobal", totalPublicitesGlobal);
            model.addAttribute("totalCAGlobal", totalCAGlobal);
            model.addAttribute("totalDiffusions", totalDiffusions);
            
            // Ajouter les montants GLOBAUX (toutes sociétés confondues)
            BigDecimal montantPayeGlobal = paiementService.getMontantTotalPayeGlobal();
            BigDecimal resteAPaerGlobal = paiementService.getResteAPaerGlobal();
            
            model.addAttribute("montantPayeGlobal", montantPayeGlobal.longValue());
            model.addAttribute("resteAPaerGlobal", Math.max(0, resteAPaerGlobal.longValue()));
            
            return "rapports/ca-total";
        } catch (Exception e) {
            model.addAttribute("error", "Erreur lors du calcul du rapport: " + e.getMessage());
            e.printStackTrace();
            return "rapports/ca-total";
        }
    }
}
