package com.example.cinema.service;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.cinema.model.Salle;
import com.example.cinema.repository.SalleRepository;

@Service
public class SalleService {

    private final SalleRepository salleRepository;

    public SalleService(SalleRepository salleRepository) {
        this.salleRepository = salleRepository;
    }

    public List<Salle> findAll() {
        return salleRepository.findAll();
    }

    public Salle findById(Long id) {
        return salleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Salle non trouvée"));
    }

    public Salle save(Salle salle) {
        return salleRepository.save(salle);
    }

    public void deleteById(Long id) {
        salleRepository.deleteById(id);
    }

    /**
     * Calcule le revenu maximum qu'une salle peut générer pour une diffusion
     * = nombre total de places
     */
    public Double calculerRevenuMaximum(Long idSalle) {
        Salle salle = findById(idSalle);
        return (double) salle.getPlaces().size();
    }

    /**
     * Retourne le détail du revenu par type de place
     */
    public Map<String, Object> obtenirDetailRevenu(Long idSalle) {
        Salle salle = findById(idSalle);

        Map<String, Long> nombrePlacesParType = salle.getPlaces().stream()
                .collect(Collectors.groupingBy(
                        place -> place.getTypePlace().getLibelle(),
                        Collectors.counting()
                ));

        return Map.of(
                "salle", salle,
                "nombrePlacesParType", nombrePlacesParType,
                "capaciteTotal", salle.getPlaces().size()
        );
    }
}
