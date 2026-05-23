package com.example.cinema.dto;

public class CATotalParFilmDTO {
    private String nomFilm;
    private Long montantTotalBillets;
    private Long montantTotalPublicites;
    private Long caTotalFilm;
    private Long nombreBillets;
    private Long nombreDiffusionsPublicitaires;

    // Constructors
    public CATotalParFilmDTO() {}

    public CATotalParFilmDTO(String nomFilm, Long montantTotalBillets, Long montantTotalPublicites, 
                             Long nombreBillets, Long nombreDiffusionsPublicitaires) {
        this.nomFilm = nomFilm;
        this.montantTotalBillets = montantTotalBillets;
        this.montantTotalPublicites = montantTotalPublicites;
        this.caTotalFilm = montantTotalBillets + montantTotalPublicites;
        this.nombreBillets = nombreBillets;
        this.nombreDiffusionsPublicitaires = nombreDiffusionsPublicitaires;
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

    public Long getMontantTotalPublicites() {
        return montantTotalPublicites;
    }

    public void setMontantTotalPublicites(Long montantTotalPublicites) {
        this.montantTotalPublicites = montantTotalPublicites;
    }

    public Long getCaTotalFilm() {
        return caTotalFilm;
    }

    public void setCaTotalFilm(Long caTotalFilm) {
        this.caTotalFilm = caTotalFilm;
    }

    public Long getNombreBillets() {
        return nombreBillets;
    }

    public void setNombreBillets(Long nombreBillets) {
        this.nombreBillets = nombreBillets;
    }

    public Long getNombreDiffusionsPublicitaires() {
        return nombreDiffusionsPublicitaires;
    }

    public void setNombreDiffusionsPublicitaires(Long nombreDiffusionsPublicitaires) {
        this.nombreDiffusionsPublicitaires = nombreDiffusionsPublicitaires;
    }

    @Override
    public String toString() {
        return "CATotalParFilmDTO{" +
                "nomFilm='" + nomFilm + '\'' +
                ", montantTotalBillets=" + montantTotalBillets +
                ", montantTotalPublicites=" + montantTotalPublicites +
                ", caTotalFilm=" + caTotalFilm +
                ", nombreBillets=" + nombreBillets +
                ", nombreDiffusionsPublicitaires=" + nombreDiffusionsPublicitaires +
                '}';
    }
}
