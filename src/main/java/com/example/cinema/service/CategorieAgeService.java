package com.example.cinema.service;

import com.example.cinema.model.CategorieAge;
import com.example.cinema.repository.CategorieAgeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategorieAgeService {

    private final CategorieAgeRepository categorieAgeRepository;

    public CategorieAgeService(CategorieAgeRepository categorieAgeRepository) {
        this.categorieAgeRepository = categorieAgeRepository;
    }

    public CategorieAge findByLibelle(String libelle) {
        return categorieAgeRepository.findByLibelle(libelle)
                .orElseThrow(() -> new RuntimeException("Catégorie d'âge non trouvée: " + libelle));
    }

    public CategorieAge findById(Long id) {
        return categorieAgeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Catégorie d'âge non trouvée avec l'ID: " + id));
    }

    public List<CategorieAge> findAll() {
        return categorieAgeRepository.findAll();
    }

    public CategorieAge save(CategorieAge categorieAge) {
        return categorieAgeRepository.save(categorieAge);
    }
}
