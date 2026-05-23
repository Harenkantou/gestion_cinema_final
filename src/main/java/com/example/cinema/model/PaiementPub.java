package com.example.cinema.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "paiements_pub")
public class PaiementPub {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPaiementPub;

    @ManyToOne
    @JoinColumn(name = "id_societe_pub", nullable = false)
    private SocietePub societePub;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal montantPaye;

    @Column(nullable = false)
    private LocalDate datePaiement;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // Constructors
    public PaiementPub() {}

    public PaiementPub(SocietePub societePub, BigDecimal montantPaye, LocalDate datePaiement) {
        this.societePub = societePub;
        this.montantPaye = montantPaye;
        this.datePaiement = datePaiement;
    }

    // Getters & Setters
    public Long getIdPaiementPub() {
        return idPaiementPub;
    }

    public void setIdPaiementPub(Long idPaiementPub) {
        this.idPaiementPub = idPaiementPub;
    }

    public SocietePub getSocietePub() {
        return societePub;
    }

    public void setSocietePub(SocietePub societePub) {
        this.societePub = societePub;
    }

    public BigDecimal getMontantPaye() {
        return montantPaye;
    }

    public void setMontantPaye(BigDecimal montantPaye) {
        this.montantPaye = montantPaye;
    }

    public LocalDate getDatePaiement() {
        return datePaiement;
    }

    public void setDatePaiement(LocalDate datePaiement) {
        this.datePaiement = datePaiement;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
