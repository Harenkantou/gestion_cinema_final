package com.example.cinema.dto;

import java.math.BigDecimal;

public class CAPubMensuelDTO {
    private String nomSociete;
    private int annee;
    private int mois;
    private Long nbDiffusions;
    private BigDecimal caTotal;

    public CAPubMensuelDTO(String nomSociete, int annee, int mois, Long nbDiffusions, BigDecimal caTotal) {
        this.nomSociete = nomSociete;
        this.annee = annee;
        this.mois = mois;
        this.nbDiffusions = nbDiffusions;
        this.caTotal = caTotal;
    }

    public String getNomSociete() {
        return nomSociete;
    }

    public void setNomSociete(String nomSociete) {
        this.nomSociete = nomSociete;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    public int getMois() {
        return mois;
    }

    public void setMois(int mois) {
        this.mois = mois;
    }

    public Long getNbDiffusions() {
        return nbDiffusions;
    }

    public void setNbDiffusions(Long nbDiffusions) {
        this.nbDiffusions = nbDiffusions;
    }

    public BigDecimal getCaTotal() {
        return caTotal;
    }

    public void setCaTotal(BigDecimal caTotal) {
        this.caTotal = caTotal;
    }
}
