package com.example.cinema.service;

import com.example.cinema.model.CoutPub;
import com.example.cinema.repository.CoutPubRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class CoutPubService {
    private final CoutPubRepository coutPubRepository;

    public CoutPubService(CoutPubRepository coutPubRepository) {
        this.coutPubRepository = coutPubRepository;
    }

    public List<CoutPub> findAll() {
        return coutPubRepository.findAll();
    }

    public CoutPub findById(Long id) {
        return coutPubRepository.findById(id).orElse(null);
    }

    public List<CoutPub> findByPubliciteId(Long idPublicite) {
        return coutPubRepository.findByPublicite_IdPubliciteOrderByDateDebutDesc(idPublicite);
    }

    public BigDecimal getCoutActuel(Long idPublicite, LocalDate date) {
        List<CoutPub> couts = findByPubliciteId(idPublicite);
        
        for (CoutPub cout : couts) {
            if ((cout.getDateDebut() == null || !date.isBefore(cout.getDateDebut())) &&
                (cout.getDateFin() == null || !date.isAfter(cout.getDateFin()))) {
                return cout.getCoutParDiffusion();
            }
        }
        
        // Coût par défaut : 200 000 Ar
        return new BigDecimal("200000");
    }

    public CoutPub save(CoutPub coutPub) {
        return coutPubRepository.save(coutPub);
    }

    public void deleteById(Long id) {
        coutPubRepository.deleteById(id);
    }
}
