package com.example.cinema.model;

import java.time.LocalDateTime;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "billet")
public class Billet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBillet;

    @Column(nullable = false)
    private LocalDateTime dateAchat = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "id_client", nullable = false)
    private Client client;

    @ManyToOne
    @JoinColumn(name = "id_seance", nullable = false)
    private Seance seance;

    @ManyToOne
    @JoinColumn(name = "id_place", nullable = false)
    private Place place;

    @ManyToOne
    @JoinColumn(name = "id_categorie_age", nullable = false)
    private CategorieAge categorieAge;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal prix;

     @ManyToOne
    @JoinColumn(name = "id_type_billet")
    private TypeBillet typeBillet;

    public Place getPlace() {
        return place;
    }
     public void setPlace(Place place) {
         this.place = place;
     }

    public CategorieAge getCategorieAge() {
        return categorieAge;
    }

    public void setCategorieAge(CategorieAge categorieAge) {
        this.categorieAge = categorieAge;
    }
    // Getters & Setters
    public Long getIdBillet() { return idBillet; }
    public void setIdBillet(Long idBillet) { this.idBillet = idBillet; }

    public LocalDateTime getDateAchat() { return dateAchat; }
    public void setDateAchat(LocalDateTime dateAchat) { this.dateAchat = dateAchat; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public Seance getSeance() { return seance; }
    public void setSeance(Seance seance) { this.seance = seance; }

    public Double getPrix() { 
        return prix != null ? prix.doubleValue() : null; 
    }
    
    public void setPrix(Double prix) { 
        this.prix = prix != null ? BigDecimal.valueOf(prix) : null; 
    }
    
    public void setPrix(BigDecimal prix) { 
        this.prix = prix; 
    }

    public TypeBillet getTypeBillet() { return typeBillet; }
    public void setTypeBillet(TypeBillet typeBillet) { this.typeBillet = typeBillet; }
}
