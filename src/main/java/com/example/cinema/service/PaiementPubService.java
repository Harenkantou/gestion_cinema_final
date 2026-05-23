package com.example.cinema.service;

import com.example.cinema.model.PaiementPub;
import com.example.cinema.repository.PaiementPubRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class PaiementPubService {
    private final PaiementPubRepository paiementPubRepository;

    public PaiementPubService(PaiementPubRepository paiementPubRepository) {
        this.paiementPubRepository = paiementPubRepository;
    }

    public List<PaiementPub> findAll() {
        return paiementPubRepository.findAll();
    }

    public PaiementPub findById(Long id) {
        return paiementPubRepository.findById(id).orElse(null);
    }

    public List<PaiementPub> findBySocietePub(Long idSocietePub) {
        return paiementPubRepository.findBySocietePub_IdSocietePub(idSocietePub);
    }

    public BigDecimal totalPaiements(Long idSocietePub) {
        return paiementPubRepository.totalPaiementsBySociete(idSocietePub);
    }

    public BigDecimal totalCouts(Long idSocietePub) {
        return paiementPubRepository.totalCoutsBySociete(idSocietePub);
    }

    public BigDecimal resteAPayer(Long idSocietePub) {
        BigDecimal reste = paiementPubRepository.resteAPayer(idSocietePub);
        return reste != null ? reste : BigDecimal.ZERO;
    }

    public PaiementPub save(PaiementPub paiementPub) {
        return paiementPubRepository.save(paiementPub);
    }

    public void deleteById(Long id) {
        paiementPubRepository.deleteById(id);
    }
}
