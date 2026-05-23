package com.example.cinema.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class CADiffusionFilmDTO {
    private String nomFilm;
    private LocalDate dateDiffusion;
    private LocalTime heureDiffusion;
    private Long montantTickets;
    private Long montantPublicites;
    private Long montantTotal;

    // Constructors
    public CADiffusionFilmDTO() {}

    public CADiffusionFilmDTO(String nomFilm, LocalDate dateDiffusion, LocalTime heureDiffusion,
                               Long montantTickets, Long montantPublicites, Long montantTotal) {
        this.nomFilm = nomFilm;
        this.dateDiffusion = dateDiffusion;
        this.heureDiffusion = heureDiffusion;
        this.montantTickets = montantTickets;
        this.montantPublicites = montantPublicites;
        this.montantTotal = montantTotal;
    }

    // Getters & Setters
    public String getNomFilm() {
        return nomFilm;
    }

    public void setNomFilm(String nomFilm) {
        this.nomFilm = nomFilm;
    }

    public LocalDate getDateDiffusion() {
        return dateDiffusion;
    }

    public void setDateDiffusion(LocalDate dateDiffusion) {
        this.dateDiffusion = dateDiffusion;
    }

    public LocalTime getHeureDiffusion() {
        return heureDiffusion;
    }

    public void setHeureDiffusion(LocalTime heureDiffusion) {
        this.heureDiffusion = heureDiffusion;
    }

    public Long getMontantTickets() {
        return montantTickets;
    }

    public void setMontantTickets(Long montantTickets) {
        this.montantTickets = montantTickets;
    }

    public Long getMontantPublicites() {
        return montantPublicites;
    }

    public void setMontantPublicites(Long montantPublicites) {
        this.montantPublicites = montantPublicites;
    }

    public Long getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(Long montantTotal) {
        this.montantTotal = montantTotal;
    }
}
