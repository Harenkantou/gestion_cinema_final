package com.example.cinema.dto;

import java.math.BigDecimal;

public class PaiementDTO {
    private Long idSocietePub;
    private BigDecimal montantPaye;
    private String description;

    // Constructors
    public PaiementDTO() {}

    public PaiementDTO(Long idSocietePub, BigDecimal montantPaye, String description) {
        this.idSocietePub = idSocietePub;
        this.montantPaye = montantPaye;
        this.description = description;
    }

    // Getters & Setters
    public Long getIdSocietePub() {
        return idSocietePub;
    }

    public void setIdSocietePub(Long idSocietePub) {
        this.idSocietePub = idSocietePub;
    }

    public BigDecimal getMontantPaye() {
        return montantPaye;
    }

    public void setMontantPaye(BigDecimal montantPaye) {
        this.montantPaye = montantPaye;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
