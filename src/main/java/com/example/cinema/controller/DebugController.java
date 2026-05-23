package com.example.cinema.controller;

import com.example.cinema.model.DiffusionPub;
import com.example.cinema.model.Publicite;
import com.example.cinema.model.SocietePub;
import com.example.cinema.service.DiffusionPubService;
import com.example.cinema.service.PubliciteService;
import com.example.cinema.service.SocietePubService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/debug")
public class DebugController {
    
    private final SocietePubService societePubService;
    private final PubliciteService publiciteService;
    private final DiffusionPubService diffusionPubService;

    public DebugController(SocietePubService societePubService,
                          PubliciteService publiciteService,
                          DiffusionPubService diffusionPubService) {
        this.societePubService = societePubService;
        this.publiciteService = publiciteService;
        this.diffusionPubService = diffusionPubService;
    }

    @GetMapping("/publicites-check")
    public Map<String, Object> checkPublicites() {
        Map<String, Object> result = new HashMap<>();
        
        List<SocietePub> societes = societePubService.findAll();
        result.put("societes_count", societes.size());
        result.put("societes", societes);
        
        List<Publicite> publicites = publiciteService.findAll();
        result.put("publicites_count", publicites.size());
        result.put("publicites", publicites);
        
        List<DiffusionPub> diffusions = diffusionPubService.findAll();
        result.put("diffusions_count", diffusions.size());
        result.put("first_diffusions", diffusions.subList(0, Math.min(5, diffusions.size())));
        
        BigDecimal ca = diffusionPubService.calculerCAPubMois(2025, 12);
        result.put("ca_decembre_2025", ca);
        
        return result;
    }
}
