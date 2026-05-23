package com.example.cinema.service;

import com.example.cinema.model.DiffusionPub;
import com.example.cinema.repository.DiffusionPubRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DiffusionPubService {

    private final DiffusionPubRepository diffusionPubRepository;

    public DiffusionPubService(DiffusionPubRepository diffusionPubRepository) {
        this.diffusionPubRepository = diffusionPubRepository;
    }

    public List<DiffusionPub> findAll() {
        return diffusionPubRepository.findAll();
    }

    public DiffusionPub findById(Long id) {
        return diffusionPubRepository.findById(id).orElse(null);
    }

    public List<DiffusionPub> findByPubliciteId(Long idPublicite) {
        return diffusionPubRepository.findByPublicite_IdPublicite(idPublicite);
    }

    public List<DiffusionPub> findBySocietePubId(Long idSocietePub) {
        return diffusionPubRepository.findByPublicite_SocietePub_IdSocietePub(idSocietePub);
    }

    public BigDecimal calculerCAPubMois(int annee, int mois) {
        BigDecimal result =
                diffusionPubRepository.calculerCAPubMois(annee, mois);
        return result != null ? result : BigDecimal.ZERO;
    }

    public BigDecimal calculerCAPubParSocieteMois(
            Long idSocietePub, int annee, int mois) {

        BigDecimal result =
                diffusionPubRepository.calculerCAPubParSocieteMois(
                        idSocietePub, annee, mois);

        return result != null ? result : BigDecimal.ZERO;
    }

    public Long countDiffusionsByParSocieteMois(
            Long idSocietePub, int annee, int mois) {

        Long result =
                diffusionPubRepository.countDiffusionsByParSocieteMois(
                        idSocietePub, annee, mois);

        return result != null ? result : 0L;
    }

    public DiffusionPub save(DiffusionPub diffusionPub) {
        return diffusionPubRepository.save(diffusionPub);
    }

    public void deleteById(Long id) {
        diffusionPubRepository.deleteById(id);
    }
}
