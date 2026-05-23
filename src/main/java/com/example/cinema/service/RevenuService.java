package com.example.cinema.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.cinema.dto.CADiffusionFilmDTO;
import com.example.cinema.dto.CAParFilmDTO;
import com.example.cinema.dto.CATotalParFilmDTO;
import com.example.cinema.model.Billet;
import com.example.cinema.model.Salle;
import com.example.cinema.model.Seance;
import com.example.cinema.repository.BilletRepository;
import com.example.cinema.repository.DiffusionPubRepository;
import com.example.cinema.repository.SalleRepository;
import com.example.cinema.repository.SeanceRepository;

@Service
public class RevenuService {

    private final BilletRepository billetRepository;
    private final SeanceRepository seanceRepository;
    private final SalleRepository salleRepository;
    private final DiffusionPubRepository diffusionPubRepository;

    // Constantes de tarification
    public static final Double PRIX_STANDARD_ADULTE = 80000.0;
    public static final Double PRIX_STANDARD_ENFANT = 40000.0; // 50% moins cher
    public static final Double PRIX_PREMIUM_ADULTE = 140000.0;
    public static final Double PRIX_PREMIUM_ENFANT = 70000.0; // 50% moins cher
    public static final Double PRIX_VIP_ADULTE = 180000.0;
    public static final Double PRIX_VIP_ENFANT = 90000.0; // 50% moins cher

    public RevenuService(BilletRepository billetRepository, SeanceRepository seanceRepository, SalleRepository salleRepository, DiffusionPubRepository diffusionPubRepository) {
        this.billetRepository = billetRepository;
        this.seanceRepository = seanceRepository;
        this.salleRepository = salleRepository;
        this.diffusionPubRepository = diffusionPubRepository;
    }

    /**
     * Calcule le chiffre d'affaires réel généré par une salle pour une séance donnée
     * en prenant en compte les billets vendus et les réductions enfants
     */
    public Double calculerRevenuSeance(Long idSeance) {
        Seance seance = seanceRepository.findById(idSeance)
                .orElseThrow(() -> new RuntimeException("Séance non trouvée"));

        List<Billet> billets = billetRepository.findBySeance(seance);

        return billets.stream()
                .mapToDouble(Billet::getPrix)
                .sum();
    }

    /**
     * Calcule le chiffre d'affaires réel pour une salle et une date donnée
     */
    public Double calculerRevenuSalleParDate(Long idSalle, LocalDate date) {
        Salle salle = salleRepository.findById(idSalle)
                .orElseThrow(() -> new RuntimeException("Salle non trouvée"));

        List<Seance> seances = seanceRepository.findBySalleAndDateSeance(salle, date);

        return seances.stream()
                .mapToDouble(seance -> calculerRevenuSeance(seance.getIdSeance()))
                .sum();
    }

    /**
     * Calcule le chiffre d'affaires réel pour une salle entre deux dates
     */
    public Double calculerRevenuSallePeriode(Long idSalle, LocalDate dateDebut, LocalDate dateFin) {
        Salle salle = salleRepository.findById(idSalle)
                .orElseThrow(() -> new RuntimeException("Salle non trouvée"));

        List<Seance> seances = seanceRepository.findBySalleAndDateSeanceBetween(salle, dateDebut, dateFin);

        return seances.stream()
                .mapToDouble(seance -> calculerRevenuSeance(seance.getIdSeance()))
                .sum();
    }

    /**
     * Calcule le prix d'un billet en fonction du type de place et du type de billet
     * Applique 50% de réduction pour les enfants sur tous les types de places
     */
    public Double calculerPrixBillet(String typePlaceLibelle, Boolean isEnfant) {
        if ("Standard".equalsIgnoreCase(typePlaceLibelle)) {
            return isEnfant ? PRIX_STANDARD_ENFANT : PRIX_STANDARD_ADULTE;
        } else if ("Premium".equalsIgnoreCase(typePlaceLibelle)) {
            return isEnfant ? PRIX_PREMIUM_ENFANT : PRIX_PREMIUM_ADULTE;
        } else if ("VIP".equalsIgnoreCase(typePlaceLibelle)) {
            return isEnfant ? PRIX_VIP_ENFANT : PRIX_VIP_ADULTE;
        } else if ("PMR".equalsIgnoreCase(typePlaceLibelle)) {
            return isEnfant ? (PRIX_STANDARD_ADULTE / 2) : PRIX_STANDARD_ADULTE;
        }
        return PRIX_STANDARD_ADULTE;
    }

    /**
     * Obtient le détail du revenu d'une séance avec breakdown par type de place
     */
    public Map<String, Object> obtenirDetailRevenuSeance(Long idSeance) {
        Seance seance = seanceRepository.findById(idSeance)
                .orElseThrow(() -> new RuntimeException("Séance non trouvée"));

        List<Billet> billets = billetRepository.findBySeance(seance);

        Map<String, Object> detail = new HashMap<>();
        detail.put("idSeance", idSeance);
        detail.put("film", seance.getFilm().getTitre());
        detail.put("salle", seance.getSalle().getNomSalle());
        detail.put("dateSeance", seance.getDateSeance());
        detail.put("heureDebut", seance.getHeureDebut());

        // Breakdown par type de place
        double revenuStandard = billets.stream()
                .filter(b -> "Standard".equalsIgnoreCase(b.getPlace().getTypePlace().getLibelle()))
                .mapToDouble(Billet::getPrix)
                .sum();

        double revenuPremium = billets.stream()
                .filter(b -> "Premium".equalsIgnoreCase(b.getPlace().getTypePlace().getLibelle()))
                .mapToDouble(Billet::getPrix)
                .sum();

        // Breakdown par type de billet
        long nombreAdultes = billets.stream()
                .filter(b -> b.getTypeBillet() != null && !b.getTypeBillet().getIsEnfant())
                .count();

        long nombreEnfants = billets.stream()
                .filter(b -> b.getTypeBillet() != null && b.getTypeBillet().getIsEnfant())
                .count();

        detail.put("revenuStandard", revenuStandard);
        detail.put("revenuPremium", revenuPremium);
        detail.put("revenuTotal", revenuStandard + revenuPremium);
        detail.put("nombreBillets", billets.size());
        detail.put("nombreAdultes", nombreAdultes);
        detail.put("nombreEnfants", nombreEnfants);

        return detail;
    }

    /**
     * Obtient le détail du revenu d'une salle pour une date donnée
     */
    public Map<String, Object> obtenirDetailRevenuSalleParDate(Long idSalle, LocalDate date) {
        Salle salle = salleRepository.findById(idSalle)
                .orElseThrow(() -> new RuntimeException("Salle non trouvée"));

        List<Seance> seances = seanceRepository.findBySalleAndDateSeance(salle, date);

        Map<String, Object> detail = new HashMap<>();
        detail.put("idSalle", idSalle);
        detail.put("nomSalle", salle.getNomSalle());
        detail.put("date", date);

        double revenuTotal = 0;
        long totalBillets = 0;
        long totalEnfants = 0;

        List<Map<String, Object>> seancesDetail = new java.util.ArrayList<>();

        for (Seance seance : seances) {
            Map<String, Object> seanceDetail = obtenirDetailRevenuSeance(seance.getIdSeance());
            seancesDetail.add(seanceDetail);

            revenuTotal += (double) seanceDetail.get("revenuTotal");
            totalBillets += (long) seanceDetail.get("nombreBillets");
            totalEnfants += (long) seanceDetail.get("nombreEnfants");
        }

        detail.put("seances", seancesDetail);
        detail.put("revenuTotal", revenuTotal);
        detail.put("totalBillets", totalBillets);
        detail.put("totalEnfants", totalEnfants);

        return detail;
    }

    /**
     * Calcule le CA par diffusion de film (tickets + publicités)
     * Retourne une liste de CADiffusionFilmDTO
     */
    public List<CADiffusionFilmDTO> calculerCAParDiffusionFilm(String nomFilm) {
        List<CADiffusionFilmDTO> resultats = new ArrayList<>();
        
        // Récupérer toutes les séances du film
        List<Seance> seances = seanceRepository.findAll().stream()
                .filter(s -> nomFilm.equalsIgnoreCase(s.getFilm().getTitre()))
                .toList();
        
        for (Seance seance : seances) {
            // Calculer le montant des tickets vendus
            List<Billet> billets = billetRepository.findBySeance(seance);
            long montantTickets = billets.stream()
                    .mapToLong(b -> b.getPrix() != null ? b.getPrix().longValue() : 0L)
                    .sum();
            
            // Calculer le montant des publicités diffusées pendant cette séance
            long montantPublicites = diffusionPubRepository.findBySeance(seance).stream()
                    .mapToLong(dp -> dp.getCoutApplique() != null ? dp.getCoutApplique().longValue() : 0L)
                    .sum();
            
            long montantTotal = montantTickets + montantPublicites;
            
            CADiffusionFilmDTO dto = new CADiffusionFilmDTO(
                    nomFilm,
                    seance.getDateSeance(),
                    seance.getHeureDebut(),
                    montantTickets,
                    montantPublicites,
                    montantTotal
            );
            
            resultats.add(dto);
        }
        
        return resultats;
    }

    /**
     * Calcule le montant total généré par les billets vendus pour chaque film
     * Retourne une liste de CAParFilmDTO avec le film et son CA billets
     */
    public List<CAParFilmDTO> calculerCAParFilm() {
        List<CAParFilmDTO> resultats = new ArrayList<>();
        
        // Récupérer tous les billets
        List<Billet> tousLesBillets = billetRepository.findAll();
        
        // Grouper par film
        Map<String, Long> montantParFilm = new HashMap<>();
        Map<String, Long> nombreBilletsParFilm = new HashMap<>();
        
        for (Billet billet : tousLesBillets) {
            String nomFilm = billet.getSeance().getFilm().getTitre();
            long montant = billet.getPrix() != null ? billet.getPrix().longValue() : 0L;
            
            montantParFilm.put(nomFilm, montantParFilm.getOrDefault(nomFilm, 0L) + montant);
            nombreBilletsParFilm.put(nomFilm, nombreBilletsParFilm.getOrDefault(nomFilm, 0L) + 1);
        }
        
        // Créer les DTOs
        for (String nomFilm : montantParFilm.keySet()) {
            CAParFilmDTO dto = new CAParFilmDTO(
                    nomFilm,
                    montantParFilm.get(nomFilm),
                    nombreBilletsParFilm.get(nomFilm)
            );
            resultats.add(dto);
        }
        
        return resultats;
    }

    /**
     * Calcule le montant total généré par les billets vendus pour un film spécifique
     */
    public CAParFilmDTO calculerCAParFilmSpecifique(String nomFilm) {
        List<Billet> billets = billetRepository.findAll().stream()
                .filter(b -> nomFilm.equalsIgnoreCase(b.getSeance().getFilm().getTitre()))
                .toList();
        
        long montantTotal = billets.stream()
                .mapToLong(b -> b.getPrix() != null ? b.getPrix().longValue() : 0L)
                .sum();
        
        return new CAParFilmDTO(nomFilm, montantTotal, (long) billets.size());
    }

    /**
     * Retourne le revenu total par diffusion, organisé par films
     * Structure: Map<nomFilm, List<CADiffusionFilmDTO>>
     * où chaque CADiffusionFilmDTO contient date, heure, et revenu total (billets + publicités)
     */
    public Map<String, List<CADiffusionFilmDTO>> calculerRevenuTotalParDiffusionParFilm() {
        Map<String, List<CADiffusionFilmDTO>> resultatParFilm = new HashMap<>();
        
        // Récupérer toutes les séances
        List<Seance> toutesLesSeances = seanceRepository.findAll();
        
        for (Seance seance : toutesLesSeances) {
            String nomFilm = seance.getFilm().getTitre();
            
            // Calculer le montant des tickets vendus pour cette séance
            List<Billet> billets = billetRepository.findBySeance(seance);
            long montantTickets = billets.stream()
                    .mapToLong(b -> b.getPrix() != null ? b.getPrix().longValue() : 0L)
                    .sum();
            
            // Calculer le montant des publicités diffusées pendant cette séance
            long montantPublicites = diffusionPubRepository.findBySeance(seance).stream()
                    .mapToLong(dp -> dp.getCoutApplique() != null ? dp.getCoutApplique().longValue() : 0L)
                    .sum();
            
            long montantTotal = montantTickets + montantPublicites;
            
            // Créer le DTO
            CADiffusionFilmDTO dto = new CADiffusionFilmDTO(
                    nomFilm,
                    seance.getDateSeance(),
                    seance.getHeureDebut(),
                    montantTickets,
                    montantPublicites,
                    montantTotal
            );
            
            // Ajouter à la Map
            resultatParFilm.computeIfAbsent(nomFilm, k -> new ArrayList<>()).add(dto);
        }
        
        return resultatParFilm;
    }

    /**
     * Retourne le revenu total pour toutes les diffusions d'un film donné
     */
    public Long calculerRevenuTotalFilm(String nomFilm) {
        Map<String, List<CADiffusionFilmDTO>> revenus = calculerRevenuTotalParDiffusionParFilm();
        
        if (!revenus.containsKey(nomFilm)) {
            return 0L;
        }
        
        return revenus.get(nomFilm).stream()
                .mapToLong(CADiffusionFilmDTO::getMontantTotal)
                .sum();
    }

    /**
     * Retourne le montant total généré par tickets pour toutes les diffusions d'un film
     */
    public Long calculerMontantTicketsParFilm(String nomFilm) {
        Map<String, List<CADiffusionFilmDTO>> revenus = calculerRevenuTotalParDiffusionParFilm();
        
        if (!revenus.containsKey(nomFilm)) {
            return 0L;
        }
        
        return revenus.get(nomFilm).stream()
                .mapToLong(CADiffusionFilmDTO::getMontantTickets)
                .sum();
    }

    /**
     * Retourne le montant total généré par publicités pour toutes les diffusions d'un film
     */
    public Long calculerMontantPublicitesParFilm(String nomFilm) {
        Map<String, List<CADiffusionFilmDTO>> revenus = calculerRevenuTotalParDiffusionParFilm();
        
        if (!revenus.containsKey(nomFilm)) {
            return 0L;
        }
        
        return revenus.get(nomFilm).stream()
                .mapToLong(CADiffusionFilmDTO::getMontantPublicites)
                .sum();
    }

    /**
     * Retourne le chiffre d'affaires total (billets + publicités) par films
     * Agrège tous les revenus (tickets et publicités) pour chaque film
     */
    public List<CATotalParFilmDTO> calculerCATotal() {
        List<CATotalParFilmDTO> resultats = new ArrayList<>();
        Map<String, Long> montantBilletsParFilm = new HashMap<>();
        Map<String, Long> montantPublicitesParFilm = new HashMap<>();
        Map<String, Long> nombreBilletsParFilm = new HashMap<>();
        Map<String, Long> nombreDiffusionsPublicsParFilm = new HashMap<>();
        
        // Traiter les billets
        List<Billet> tousLesBillets = billetRepository.findAll();
        for (Billet billet : tousLesBillets) {
            String nomFilm = billet.getSeance().getFilm().getTitre();
            long montant = billet.getPrix() != null ? billet.getPrix().longValue() : 0L;
            
            montantBilletsParFilm.put(nomFilm, montantBilletsParFilm.getOrDefault(nomFilm, 0L) + montant);
            nombreBilletsParFilm.put(nomFilm, nombreBilletsParFilm.getOrDefault(nomFilm, 0L) + 1);
        }
        
        // Traiter les publicités
        List<Seance> toutesLesSeances = seanceRepository.findAll();
        for (Seance seance : toutesLesSeances) {
            String nomFilm = seance.getFilm().getTitre();
            
            long montantPubs = diffusionPubRepository.findBySeance(seance).stream()
                    .mapToLong(dp -> dp.getCoutApplique() != null ? dp.getCoutApplique().longValue() : 0L)
                    .sum();
            
            long nombrePubs = diffusionPubRepository.findBySeance(seance).size();
            
            montantPublicitesParFilm.put(nomFilm, montantPublicitesParFilm.getOrDefault(nomFilm, 0L) + montantPubs);
            nombreDiffusionsPublicsParFilm.put(nomFilm, nombreDiffusionsPublicsParFilm.getOrDefault(nomFilm, 0L) + nombrePubs);
        }
        
        // Créer les DTOs en fusionnant les données
        for (String nomFilm : montantBilletsParFilm.keySet()) {
            CATotalParFilmDTO dto = new CATotalParFilmDTO(
                    nomFilm,
                    montantBilletsParFilm.getOrDefault(nomFilm, 0L),
                    montantPublicitesParFilm.getOrDefault(nomFilm, 0L),
                    nombreBilletsParFilm.getOrDefault(nomFilm, 0L),
                    nombreDiffusionsPublicsParFilm.getOrDefault(nomFilm, 0L)
            );
            resultats.add(dto);
        }
        
        // Ajouter les films avec uniquement des publicités (pas de billets)
        for (String nomFilm : montantPublicitesParFilm.keySet()) {
            if (!montantBilletsParFilm.containsKey(nomFilm)) {
                CATotalParFilmDTO dto = new CATotalParFilmDTO(
                        nomFilm,
                        0L,
                        montantPublicitesParFilm.getOrDefault(nomFilm, 0L),
                        0L,
                        nombreDiffusionsPublicsParFilm.getOrDefault(nomFilm, 0L)
                );
                resultats.add(dto);
            }
        }
        
        return resultats;
    }

    /**
     * Retourne le CA total pour un film spécifique (billets + publicités)
     */
    public CATotalParFilmDTO calculerCATotalParFilm(String nomFilm) {
        List<CATotalParFilmDTO> tous = calculerCATotal();
        return tous.stream()
                .filter(ca -> ca.getNomFilm().equalsIgnoreCase(nomFilm))
                .findFirst()
                .orElse(new CATotalParFilmDTO(nomFilm, 0L, 0L, 0L, 0L));
    }
    

    
}

