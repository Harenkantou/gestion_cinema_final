package com.example.cinema.dto;

public class CAParFilmDTO {
    private String nomFilm;
    private Long montantTotalBillets;
    private Long nombreBillets;

    // Constructors
    public CAParFilmDTO() {}

    public CAParFilmDTO(String nomFilm, Long montantTotalBillets, Long nombreBillets) {
        this.nomFilm = nomFilm;
        this.montantTotalBillets = montantTotalBillets;
        this.nombreBillets = nombreBillets;
    }

    // Getters & Setters
    public String getNomFilm() {
        return nomFilm;
    }

    public void setNomFilm(String nomFilm) {
        this.nomFilm = nomFilm;
    }

    public Long getMontantTotalBillets() {
        return montantTotalBillets;
    }

    public void setMontantTotalBillets(Long montantTotalBillets) {
        this.montantTotalBillets = montantTotalBillets;
    }

    public Long getNombreBillets() {
        return nombreBillets;
    }

    public void setNombreBillets(Long nombreBillets) {
        this.nombreBillets = nombreBillets;
    }

    @Override
    public String toString() {
        return "CAParFilmDTO{" +
                "nomFilm='" + nomFilm + '\'' +
                ", montantTotalBillets=" + montantTotalBillets +
                ", nombreBillets=" + nombreBillets +
                '}';
    }
}
