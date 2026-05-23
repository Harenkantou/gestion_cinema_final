package com.example.cinema.dto;

public class RevenueAvecPaiementDTO {
    private String nomFilm;
    private String nomSociete;
    private Long montantDiffusions;
    private Long montantPaye;
    private Long resteAPayer;

    // Constructors
    public RevenueAvecPaiementDTO() {}

    public RevenueAvecPaiementDTO(String nomFilm, String nomSociete, Long montantDiffusions, 
                                  Long montantPaye, Long resteAPayer) {
        this.nomFilm = nomFilm;
        this.nomSociete = nomSociete;
        this.montantDiffusions = montantDiffusions;
        this.montantPaye = montantPaye;
        this.resteAPayer = resteAPayer;
    }

    // Getters & Setters
    public String getNomFilm() {
        return nomFilm;
    }

    public void setNomFilm(String nomFilm) {
        this.nomFilm = nomFilm;
    }

    public String getNomSociete() {
        return nomSociete;
    }

    public void setNomSociete(String nomSociete) {
        this.nomSociete = nomSociete;
    }

    public Long getMontantDiffusions() {
        return montantDiffusions;
    }

    public void setMontantDiffusions(Long montantDiffusions) {
        this.montantDiffusions = montantDiffusions;
    }

    public Long getMontantPaye() {
        return montantPaye;
    }

    public void setMontantPaye(Long montantPaye) {
        this.montantPaye = montantPaye;
    }

    public Long getResteAPayer() {
        return resteAPayer;
    }

    public void setResteAPayer(Long resteAPayer) {
        this.resteAPayer = resteAPayer;
    }

    @Override
    public String toString() {
        return "RevenueAvecPaiementDTO{" +
                "nomFilm='" + nomFilm + '\'' +
                ", nomSociete='" + nomSociete + '\'' +
                ", montantDiffusions=" + montantDiffusions +
                ", montantPaye=" + montantPaye +
                ", resteAPayer=" + resteAPayer +
                '}';
    }
}
