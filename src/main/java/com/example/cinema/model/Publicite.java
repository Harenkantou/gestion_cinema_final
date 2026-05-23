package com.example.cinema.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "publicites")
public class Publicite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPublicite;

    @ManyToOne
    @JoinColumn(name = "id_societe_pub", nullable = false)
    private SocietePub societePub;

    @Column(nullable = false)
    private String titre;

    private Integer dureeSecondes;

    @Column(columnDefinition = "VARCHAR(20) DEFAULT 'ACTIF'")
    private String statut = "ACTIF";

    @Column(columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

    public Publicite() {}

    public Publicite(SocietePub societePub, String titre, Integer dureeSecondes) {
        this.societePub = societePub;
        this.titre = titre;
        this.dureeSecondes = dureeSecondes;
        this.statut = "ACTIF";
        this.createdAt = LocalDateTime.now();
    }

    public Long getIdPublicite() {
        return idPublicite;
    }

    public void setIdPublicite(Long idPublicite) {
        this.idPublicite = idPublicite;
    }

    public SocietePub getSocietePub() {
        return societePub;
    }

    public void setSocietePub(SocietePub societePub) {
        this.societePub = societePub;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public Integer getDureeSecondes() {
        return dureeSecondes;
    }

    public void setDureeSecondes(Integer dureeSecondes) {
        this.dureeSecondes = dureeSecondes;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
