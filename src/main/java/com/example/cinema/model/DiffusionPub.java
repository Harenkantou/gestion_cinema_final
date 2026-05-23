package com.example.cinema.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "diffusions_pub")
public class DiffusionPub {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDiffusionPub;

    @ManyToOne
    @JoinColumn(name = "id_publicite", nullable = false)
    private Publicite publicite;

    @ManyToOne
    @JoinColumn(name = "id_seance", nullable = false)
    private Seance seance;

    @Column(columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime dateDiffusion;

    @Column(nullable = false)
    private BigDecimal coutApplique;

    @Column(columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

    public DiffusionPub() {}

    public DiffusionPub(Publicite publicite, Seance seance, BigDecimal coutApplique) {
        this.publicite = publicite;
        this.seance = seance;
        this.dateDiffusion = LocalDateTime.now();
        this.coutApplique = coutApplique;
        this.createdAt = LocalDateTime.now();
    }

    public Long getIdDiffusionPub() {
        return idDiffusionPub;
    }

    public void setIdDiffusionPub(Long idDiffusionPub) {
        this.idDiffusionPub = idDiffusionPub;
    }

    public Publicite getPublicite() {
        return publicite;
    }

    public void setPublicite(Publicite publicite) {
        this.publicite = publicite;
    }

    public Seance getSeance() {
        return seance;
    }

    public void setSeance(Seance seance) {
        this.seance = seance;
    }

    public LocalDateTime getDateDiffusion() {
        return dateDiffusion;
    }

    public void setDateDiffusion(LocalDateTime dateDiffusion) {
        this.dateDiffusion = dateDiffusion;
    }

    public BigDecimal getCoutApplique() {
        return coutApplique;
    }

    public void setCoutApplique(BigDecimal coutApplique) {
        this.coutApplique = coutApplique;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
