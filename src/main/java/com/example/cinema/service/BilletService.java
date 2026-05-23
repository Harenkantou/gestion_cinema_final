package com.example.cinema.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.cinema.model.Billet;
import com.example.cinema.model.Client;
import com.example.cinema.model.Place;
import com.example.cinema.model.Seance;
import com.example.cinema.model.TypeBillet;
import com.example.cinema.repository.BilletRepository;

@Service
public class BilletService {

    private final BilletRepository billetRepository;
    private final TypeBilletService typeBilletService;

    public BilletService(BilletRepository billetRepository, TypeBilletService typeBilletService) {
        this.billetRepository = billetRepository;
        this.typeBilletService = typeBilletService;
    }

    public List<Billet> findAll() {
        return billetRepository.findAll();
    }

    public Billet save(Billet billet) {
        return billetRepository.save(billet);
    }

    public Billet findById(Long id) {
        return billetRepository.findById(id).orElseThrow(() -> new RuntimeException("Billet non trouvé"));
    }

    public void deleteById(Long id) {
        billetRepository.deleteById(id);
    }

    public List<Billet> findByClient(Client client) {
        return billetRepository.findByClient(client);
    }

    public List<Billet> findBySeance(Seance seance) {
        return billetRepository.findBySeance(seance);
    }

    public boolean isPlaceReserved(Seance seance, Place place) {
        return billetRepository.findBySeanceAndPlace(seance, place).isPresent();
    }

    /**
     * Crée et sauvegarde un billet avec le calcul automatique du prix
     * en fonction du type de place et du type de billet (enfant ou adulte)
     */
    public Billet creerBillet(Client client, Seance seance, Place place, TypeBillet typeBillet) {
        // Vérifier que la place n'est pas déjà réservée
        if (isPlaceReserved(seance, place)) {
            throw new RuntimeException("Cette place est déjà réservée pour cette séance");
        }

        // Calculer le prix selon le type de place et le type de billet
        Double prix = calculerPrixBillet(place.getTypePlace().getLibelle(), typeBillet.getIsEnfant());

        // Créer et sauvegarder le billet
        Billet billet = new Billet();
        billet.setClient(client);
        billet.setSeance(seance);
        billet.setPlace(place);
        billet.setTypeBillet(typeBillet);
        billet.setPrix(prix);

        return save(billet);
    }

    /**
     * Crée un billet pour un adulte
     */
    public Billet creerBilletAdulte(Client client, Seance seance, Place place) {
        TypeBillet typeAdulte = typeBilletService.getTypeBilletAdulte();
        return creerBillet(client, seance, place, typeAdulte);
    }

    /**
     * Crée un billet pour un enfant
     */
    public Billet creerBilletEnfant(Client client, Seance seance, Place place) {
        TypeBillet typeEnfant = typeBilletService.getTypeBilletEnfant();
        return creerBillet(client, seance, place, typeEnfant);
    }

    /**
     * Calcule le prix d'un billet selon le type de place et le type de billet
     * Applique la réduction enfant (50%)
     */
    public Double calculerPrixBillet(String typePlaceLibelle, Boolean isEnfant) {
        if ("Standard".equalsIgnoreCase(typePlaceLibelle)) {
            return isEnfant ? 40000.0 : 80000.0; // Réduction enfant 50%
        } else if ("Premium".equalsIgnoreCase(typePlaceLibelle)) {
            return isEnfant ? 70000.0 : 140000.0; // Réduction enfant 50%
        } else if ("VIP".equalsIgnoreCase(typePlaceLibelle)) {
            return isEnfant ? 90000.0 : 180000.0; // Réduction enfant 50%
        } else if ("PMR".equalsIgnoreCase(typePlaceLibelle)) {
            return isEnfant ? 10000.0 : 20000.0; // Même prix que standard avec réduction 50%
        }
        return 20000.0;
    }

    
}
