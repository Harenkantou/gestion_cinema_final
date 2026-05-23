package com.example.cinema.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "cout_pub")
public class CoutPub {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCoutPub;

    @ManyToOne
    @JoinColumn(name = "id_publicite")
    private Publicite publicite;

    @Column(nullable = false, columnDefinition = "NUMERIC(10,2) DEFAULT 200000")
    private BigDecimal coutParDiffusion = new BigDecimal("200000");

    @Column(nullable = false)
    private LocalDate dateDebut;

    private LocalDate dateFin;

    @Column(columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

    public CoutPub() {}

    public CoutPub(Publicite publicite, BigDecimal coutParDiffusion, LocalDate dateDebut) {
        this.publicite = publicite;
        this.coutParDiffusion = coutParDiffusion;
        this.dateDebut = dateDebut;
        this.createdAt = LocalDateTime.now();
    }

    public Long getIdCoutPub() {
        return idCoutPub;
    }

    public void setIdCoutPub(Long idCoutPub) {
        this.idCoutPub = idCoutPub;
    }

    public Publicite getPublicite() {
        return publicite;
    }

    public void setPublicite(Publicite publicite) {
        this.publicite = publicite;
    }

    public BigDecimal getCoutParDiffusion() {
        return coutParDiffusion;
    }

    public void setCoutParDiffusion(BigDecimal coutParDiffusion) {
        this.coutParDiffusion = coutParDiffusion;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
