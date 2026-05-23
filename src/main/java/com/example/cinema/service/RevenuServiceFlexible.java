package com.example.cinema.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.cinema.model.Billet;
import com.example.cinema.model.CategorieAge;
import com.example.cinema.model.Place;
import com.example.cinema.model.PrixBase;
import com.example.cinema.model.Salle;
import com.example.cinema.model.Seance;
import com.example.cinema.repository.BilletRepository;
import com.example.cinema.repository.CategorieAgeRepository;
import com.example.cinema.repository.PlaceRepository;
import com.example.cinema.repository.PrixBaseRepository;
import com.example.cinema.repository.SalleRepository;
import com.example.cinema.repository.SeanceRepository;

@Service
public class RevenuServiceFlexible {

    private final BilletRepository billetRepository;
    private final SeanceRepository seanceRepository;
    private final SalleRepository salleRepository;
    private final PlaceRepository placeRepository;
    private final PrixBaseRepository prixBaseRepository;
    private final CategorieAgeRepository categorieAgeRepository;

    public RevenuServiceFlexible(BilletRepository billetRepository, 
                                SeanceRepository seanceRepository, 
                                SalleRepository salleRepository,
                                PlaceRepository placeRepository,
                                PrixBaseRepository prixBaseRepository,
                                CategorieAgeRepository categorieAgeRepository) {
        this.billetRepository = billetRepository;
        this.seanceRepository = seanceRepository;
        this.salleRepository = salleRepository;
        this.placeRepository = placeRepository;
        this.prixBaseRepository = prixBaseRepository;
        this.categorieAgeRepository = categorieAgeRepository;
    }

    /**
     * Calcule le revenu RÉEL généré par une séance (billets vendus)
     * @param idSeance ID de la séance
     * @return Revenu total en Ariary
     */
    public BigDecimal calculerRevenuSeance(Long idSeance) {
        Seance seance = seanceRepository.findById(idSeance)
                .orElseThrow(() -> new RuntimeException("Séance non trouvée avec l'ID: " + idSeance));

        List<Billet> billets = billetRepository.findBySeance(seance);

        return billets.stream()
                .map(b -> BigDecimal.valueOf(b.getPrix()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Calcule le revenu POTENTIEL MAXIMUM d'une salle pour une séance
     * (en supposant que toutes les places sont vendues au tarif adulte)
     * @param idSeance ID de la séance
     * @return Revenu potentiel maximum en Ariary
     */
    public BigDecimal calculerRevenuMaxSeance(Long idSeance) {
        Seance seance = seanceRepository.findById(idSeance)
                .orElseThrow(() -> new RuntimeException("Séance non trouvée avec l'ID: " + idSeance));

        List<Place> places = placeRepository.findBySalle(seance.getSalle());
        CategorieAge categorieAdulte = categorieAgeRepository.findByLibelle("Adulte")
                .orElseThrow(() -> new RuntimeException("Catégorie 'Adulte' non trouvée"));

        BigDecimal revenuMax = BigDecimal.ZERO;
        for (Place place : places) {
            PrixBase prixBase = prixBaseRepository.findByTypePlaceAndCategorieAge(place.getTypePlace(), categorieAdulte)
                    .orElse(null);
            if (prixBase != null) {
                revenuMax = revenuMax.add(prixBase.getPrix());
            }
        }
        return revenuMax;
    }

    /**
     * Calcule le revenu RÉEL pour une salle et une date donnée
     * @param idSalle ID de la salle
     * @param date Date de la séance
     * @return Revenu total réel en Ariary
     */
    public BigDecimal calculerRevenuSalleParDate(Long idSalle, LocalDate date) {
        Salle salle = salleRepository.findById(idSalle)
                .orElseThrow(() -> new RuntimeException("Salle non trouvée avec l'ID: " + idSalle));

        List<Seance> seances = seanceRepository.findBySalleAndDateSeance(salle, date);

        return seances.stream()
                .map(seance -> calculerRevenuSeance(seance.getIdSeance()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Calcule le revenu RÉEL pour une salle sur une période donnée
     * @param idSalle ID de la salle
     * @param dateDebut Date de début
     * @param dateFin Date de fin
     * @return Revenu total réel en Ariary
     */
    public BigDecimal calculerRevenuSallePeriode(Long idSalle, LocalDate dateDebut, LocalDate dateFin) {
        Salle salle = salleRepository.findById(idSalle)
                .orElseThrow(() -> new RuntimeException("Salle non trouvée avec l'ID: " + idSalle));

        List<Seance> seances = seanceRepository.findBySalleAndDateSeanceBetween(salle, dateDebut, dateFin);

        return seances.stream()
                .map(seance -> calculerRevenuSeance(seance.getIdSeance()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Obtient le détail du revenu d'une séance avec breakdown par catégorie d'âge et type de place
     * @param idSeance ID de la séance
     * @return Map contenant le détail du revenu
     */
    public Map<String, Object> obtenirDetailRevenuSeance(Long idSeance) {
        Seance seance = seanceRepository.findById(idSeance)
                .orElseThrow(() -> new RuntimeException("Séance non trouvée avec l'ID: " + idSeance));

        List<Billet> billets = billetRepository.findBySeance(seance);

        Map<String, Object> detail = new HashMap<>();
        Map<String, Object> breakdown = new HashMap<>();
        BigDecimal revenuTotal = BigDecimal.ZERO;

        // Grouper par type de place et catégorie d'âge
        for (Billet billet : billets) {
            String key = billet.getPlace().getTypePlace().getLibelle() + " - " + 
                        billet.getCategorieAge().getLibelle();
            
            if (!breakdown.containsKey(key)) {
                breakdown.put(key, new HashMap<String, Object>());
            }

            @SuppressWarnings("unchecked")
            Map<String, Object> typePrixData = (Map<String, Object>) breakdown.get(key);
            Integer count = (Integer) typePrixData.getOrDefault("count", 0);
            BigDecimal subtotal = (BigDecimal) typePrixData.getOrDefault("subtotal", BigDecimal.ZERO);

            typePrixData.put("count", count + 1);
            typePrixData.put("subtotal", subtotal.add(BigDecimal.valueOf(billet.getPrix())));

            revenuTotal = revenuTotal.add(BigDecimal.valueOf(billet.getPrix()));
        }

        detail.put("idSeance", idSeance);
        detail.put("film", seance.getFilm().getTitre());
        detail.put("salle", seance.getSalle().getNomSalle());
        detail.put("dateSeance", seance.getDateSeance());
        detail.put("heureDebut", seance.getHeureDebut());
        detail.put("nombreBillets", billets.size());
        detail.put("revenuTotal", revenuTotal);
        detail.put("breakdown", breakdown);

        return detail;
    }

    /**
     * Obtient le résumé financier complet d'une salle
     * @param idSalle ID de la salle
     * @return Map contenant le résumé financier
     */
    public Map<String, Object> obtenirResumeSalle(Long idSalle) {
        Salle salle = salleRepository.findById(idSalle)
                .orElseThrow(() -> new RuntimeException("Salle non trouvée avec l'ID: " + idSalle));

        List<Seance> seances = seanceRepository.findBySalle(salle);
        BigDecimal revenuTotal = BigDecimal.ZERO;
        Integer totalBillets = 0;

        for (Seance seance : seances) {
            List<Billet> billets = billetRepository.findBySeance(seance);
            totalBillets += billets.size();
            for (Billet billet : billets) {
                revenuTotal = revenuTotal.add(BigDecimal.valueOf(billet.getPrix()));
            }
        }

        Map<String, Object> resume = new HashMap<>();
        resume.put("idSalle", idSalle);
        resume.put("nomSalle", salle.getNomSalle());
        resume.put("capacite", salle.getCapacite());
        resume.put("totalSeances", seances.size());
        resume.put("totalBillets", totalBillets);
        resume.put("revenuTotal", revenuTotal);
        resume.put("tauxOccupation", seances.isEmpty() ? 0 : 
                   (double) totalBillets / (seances.size() * salle.getCapacite()) * 100);

        return resume;
    }

    /**
     * Calcule le prix flexible d'un billet selon le type de place et la catégorie d'âge
     * @param typePlaceLibelle Type de place (VIP, Premium, Standard)
     * @param categorieAgeLibelle Catégorie d'âge (Enfant, Ado, Adulte)
     * @return Prix en Ariary
     */
    public BigDecimal calculerPrixBillet(String typePlaceLibelle, String categorieAgeLibelle) {
        com.example.cinema.model.TypePlace typePlace = 
            (com.example.cinema.model.TypePlace) placeRepository.findAll().stream()
                .map(Place::getTypePlace)
                .filter(tp -> tp.getLibelle().equalsIgnoreCase(typePlaceLibelle))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Type de place non trouvé: " + typePlaceLibelle));

        CategorieAge categorieAge = categorieAgeRepository.findByLibelle(categorieAgeLibelle)
                .orElseThrow(() -> new RuntimeException("Catégorie d'âge non trouvée: " + categorieAgeLibelle));

        return prixBaseRepository.findByTypePlaceAndCategorieAge(typePlace, categorieAge)
                .map(PrixBase::getPrix)
                .orElseThrow(() -> new RuntimeException(
                    "Prix non trouvé pour type: " + typePlaceLibelle + 
                    " et catégorie: " + categorieAgeLibelle));
    }
}
