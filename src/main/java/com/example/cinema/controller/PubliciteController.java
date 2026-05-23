package com.example.cinema.controller;

import com.example.cinema.model.DiffusionPub;
import com.example.cinema.model.SocietePub;
import com.example.cinema.service.DiffusionPubService;
import com.example.cinema.service.SocietePubService;
import com.example.cinema.service.PaiementPubService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.http.ResponseEntity;
import java.math.BigDecimal;
import java.time.YearMonth;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/publicites")
public class PubliciteController {
    
    private final SocietePubService societePubService;
    private final DiffusionPubService diffusionPubService;
    private final PaiementPubService paiementPubService;

    public PubliciteController(SocietePubService societePubService,
                             DiffusionPubService diffusionPubService,
                             PaiementPubService paiementPubService) {
        this.societePubService = societePubService;
        this.diffusionPubService = diffusionPubService;
        this.paiementPubService = paiementPubService;
    }

    // ========== PAGE ACCUEIL PUBLICITES ==========
    @GetMapping
    public String listPublicites(Model model) {
        List<SocietePub> societes = societePubService.findAll();
        model.addAttribute("societes", societes);
        return "publicites/index";
    }

    // ========== PAGE DEBUG ==========
    @GetMapping("/debug")
    public String debug(Model model) {
        List<SocietePub> societes = societePubService.findAll();
        List<DiffusionPub> diffusions = diffusionPubService.findAll();
        
        model.addAttribute("societes", societes);
        model.addAttribute("diffusions", diffusions);
        return "publicites/debug";
    }

    // ========== CA MENSUEL PAR MOIS ==========
    @GetMapping("/ca-mensuel")
    public String caMensuel(
            @RequestParam(required = false) Integer annee,
            @RequestParam(required = false) Integer mois,
            Model model) {
        
        // Décembre 2025 par défaut
        if (annee == null) annee = 2025;
        if (mois == null) mois = 12;

        BigDecimal caTotal = diffusionPubService.calculerCAPubMois(annee, mois);
        List<SocietePub> societes = societePubService.findAll();

        List<Map<String, Object>> detailsBySociete = new ArrayList<>();
        for (SocietePub societe : societes) {
            BigDecimal ca = diffusionPubService.calculerCAPubParSocieteMois(societe.getIdSocietePub(), annee, mois);
            Long nbDiffusions = diffusionPubService.countDiffusionsByParSocieteMois(societe.getIdSocietePub(), annee, mois);
            
            if (ca.compareTo(BigDecimal.ZERO) > 0) {
                Map<String, Object> detail = new HashMap<>();
                detail.put("societe", societe);
                detail.put("nbDiffusions", nbDiffusions);
                detail.put("ca", ca);
                detailsBySociete.add(detail);
            }
        }

        model.addAttribute("annee", annee);
        model.addAttribute("mois", mois);
        model.addAttribute("caTotal", caTotal);
        model.addAttribute("details", detailsBySociete);
        return "publicites/ca-mensuel";
    }

    // ========== CA MENSUEL PAR SOCIETE ==========
    @GetMapping("/ca-mensuel/societe/{idSociete}")
    public String caMensuelBySociete(
            @PathVariable Long idSociete,
            @RequestParam(required = false) Integer annee,
            @RequestParam(required = false) Integer mois,
            Model model) {
        
        SocietePub societe = societePubService.findById(idSociete);
        if (societe == null) {
            return "redirect:/publicites";
        }

        YearMonth now = YearMonth.now();
        if (annee == null) annee = now.getYear();
        if (mois == null) mois = now.getMonthValue();

        BigDecimal ca = diffusionPubService.calculerCAPubParSocieteMois(idSociete, annee, mois);
        Long nbDiffusions = diffusionPubService.countDiffusionsByParSocieteMois(idSociete, annee, mois);

        model.addAttribute("societe", societe);
        model.addAttribute("annee", annee);
        model.addAttribute("mois", mois);
        model.addAttribute("ca", ca);
        model.addAttribute("nbDiffusions", nbDiffusions);
        return "publicites/ca-societe";
    }

    // ========== API REST : CA MENSUEL ==========
    @GetMapping("/api/ca-mensuel")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> apiCaMensuel(
            @RequestParam int annee,
            @RequestParam int mois) {
        
        BigDecimal caTotal = diffusionPubService.calculerCAPubMois(annee, mois);
        List<SocietePub> societes = societePubService.findAll();

        Map<String, Object> response = new HashMap<>();
        response.put("annee", annee);
        response.put("mois", mois);
        response.put("caTotal", caTotal);
        
        List<Map<String, Object>> details = new ArrayList<>();
        for (SocietePub societe : societes) {
            BigDecimal ca = diffusionPubService.calculerCAPubParSocieteMois(societe.getIdSocietePub(), annee, mois);
            Long nbDiffusions = diffusionPubService.countDiffusionsByParSocieteMois(societe.getIdSocietePub(), annee, mois);
            
            Map<String, Object> detail = new HashMap<>();
            detail.put("nomSociete", societe.getNomSociete());
            detail.put("nbDiffusions", nbDiffusions);
            detail.put("ca", ca);
            
            details.add(detail);
        }
        
        response.put("details", details);
        return ResponseEntity.ok(response);
    }

    // ========== LISTE DES DIFFUSIONS ==========
    @GetMapping("/diffusions")
    public String listDiffusions(Model model) {
        List<DiffusionPub> diffusions = diffusionPubService.findAll();
        model.addAttribute("diffusions", diffusions);
        return "publicites/diffusions";
    }

    // ========== DETAIL DIFFUSIONS PAR SOCIETE ==========
    @GetMapping("/diffusions/societe/{idSociete}")
    public String diffusionsBySociete(@PathVariable Long idSociete, Model model) {
        SocietePub societe = societePubService.findById(idSociete);
        if (societe == null) {
            return "redirect:/publicites";
        }

        List<DiffusionPub> diffusions = diffusionPubService.findBySocietePubId(idSociete);
        
        BigDecimal caTotal = diffusions.stream()
            .map(DiffusionPub::getCoutApplique)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        model.addAttribute("societe", societe);
        model.addAttribute("diffusions", diffusions);
        model.addAttribute("caTotal", caTotal);
        model.addAttribute("nbDiffusions", diffusions.size());
        return "publicites/diffusions-societe";
    }

    // ========== PAIEMENTS ET RESTE À PAYER ==========
    @GetMapping("/paiements")
    public String listPaiements(Model model) {
        List<SocietePub> societes = societePubService.findAll();
        List<Map<String, Object>> paiementsDetail = new ArrayList<>();

        for (SocietePub societe : societes) {
            Map<String, Object> detail = new HashMap<>();
            detail.put("societe", societe);
            detail.put("paiements", paiementPubService.findBySocietePub(societe.getIdSocietePub()));
            detail.put("totalCouts", paiementPubService.totalCouts(societe.getIdSocietePub()));
            detail.put("totalPaiements", paiementPubService.totalPaiements(societe.getIdSocietePub()));
            detail.put("resteAPayer", paiementPubService.resteAPayer(societe.getIdSocietePub()));
            paiementsDetail.add(detail);
        }

        model.addAttribute("paiementsDetail", paiementsDetail);
        return "publicites/paiements";
    }

    // ========== PAIEMENTS D'UNE SOCIETE ==========
    @GetMapping("/paiements/societe/{idSociete}")
    public String paiementsBySociete(@PathVariable Long idSociete, Model model) {
        SocietePub societe = societePubService.findById(idSociete);
        if (societe == null) {
            return "redirect:/publicites/paiements";
        }

        BigDecimal totalCouts = paiementPubService.totalCouts(idSociete);
        BigDecimal totalPaiements = paiementPubService.totalPaiements(idSociete);
        BigDecimal resteAPayer = paiementPubService.resteAPayer(idSociete);

        // Convertir LocalDate en Date pour JSP
        var paiements = paiementPubService.findBySocietePub(idSociete);
        var paiementsConverted = new ArrayList<>(paiements);

        model.addAttribute("societe", societe);
        model.addAttribute("paiements", paiementsConverted);
        model.addAttribute("totalCouts", totalCouts);
        model.addAttribute("totalPaiements", totalPaiements);
        model.addAttribute("resteAPayer", resteAPayer);
        return "publicites/paiements-societe";
    }
}

