package com.example.cinema.dto;

import java.math.BigDecimal;

public class DiffusionPubDTO {
    private Long idDiffusionPub;
    private String titrePub;
    private String nomSociete;
    private BigDecimal coutApplique;
    private String dateDiffusion;

    public DiffusionPubDTO(Long idDiffusionPub, String titrePub, String nomSociete, BigDecimal coutApplique, String dateDiffusion) {
        this.idDiffusionPub = idDiffusionPub;
        this.titrePub = titrePub;
        this.nomSociete = nomSociete;
        this.coutApplique = coutApplique;
        this.dateDiffusion = dateDiffusion;
    }

    public Long getIdDiffusionPub() {
        return idDiffusionPub;
    }

    public void setIdDiffusionPub(Long idDiffusionPub) {
        this.idDiffusionPub = idDiffusionPub;
    }

    public String getTitrePub() {
        return titrePub;
    }

    public void setTitrePub(String titrePub) {
        this.titrePub = titrePub;
    }

    public String getNomSociete() {
        return nomSociete;
    }

    public void setNomSociete(String nomSociete) {
        this.nomSociete = nomSociete;
    }

    public BigDecimal getCoutApplique() {
        return coutApplique;
    }

    public void setCoutApplique(BigDecimal coutApplique) {
        this.coutApplique = coutApplique;
    }

    public String getDateDiffusion() {
        return dateDiffusion;
    }

    public void setDateDiffusion(String dateDiffusion) {
        this.dateDiffusion = dateDiffusion;
    }
}
