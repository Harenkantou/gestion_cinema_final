package com.example.cinema.service;

import com.example.cinema.model.PrixBase;
import com.example.cinema.model.TypePlace;
import com.example.cinema.model.CategorieAge;
import com.example.cinema.repository.PrixBaseRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class PrixBaseService {

    private final PrixBaseRepository prixBaseRepository;

    public PrixBaseService(PrixBaseRepository prixBaseRepository) {
        this.prixBaseRepository = prixBaseRepository;
    }

    /**
     * Obtient le prix de base pour un type de place et une catégorie d'âge donnés
     */
    public BigDecimal getPrix(TypePlace typePlace, CategorieAge categorieAge) {
        return prixBaseRepository.findByTypePlaceAndCategorieAge(typePlace, categorieAge)
                .map(PrixBase::getPrix)
                .orElseThrow(() -> new RuntimeException(
                    "Prix non trouvé pour type: " + typePlace.getLibelle() + 
                    " et catégorie: " + categorieAge.getLibelle()));
    }

    /**
     * Obtient le prix de base pour un type de place et une catégorie d'âge donnés
     */
    public PrixBase findByTypePlaceAndCategorieAge(TypePlace typePlace, CategorieAge categorieAge) {
        return prixBaseRepository.findByTypePlaceAndCategorieAge(typePlace, categorieAge)
                .orElseThrow(() -> new RuntimeException(
                    "Prix non trouvé pour type: " + typePlace.getLibelle() + 
                    " et catégorie: " + categorieAge.getLibelle()));
    }

    /**
     * Obtient tous les prix pour un type de place
     */
    public List<PrixBase> findByTypePlace(TypePlace typePlace) {
        return prixBaseRepository.findByTypePlace(typePlace);
    }

    /**
     * Obtient tous les prix pour une catégorie d'âge
     */
    public List<PrixBase> findByCategorieAge(CategorieAge categorieAge) {
        return prixBaseRepository.findByCategorieAge(categorieAge);
    }

    /**
     * Sauvegarde un nouveau prix de base
     */
    public PrixBase save(PrixBase prixBase) {
        return prixBaseRepository.save(prixBase);
    }

    /**
     * Obtient tous les prix de base
     */
    public List<PrixBase> findAll() {
        return prixBaseRepository.findAll();
    }
}
