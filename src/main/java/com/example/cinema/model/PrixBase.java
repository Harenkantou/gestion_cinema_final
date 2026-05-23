package com.example.cinema.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.math.BigDecimal;

@Entity
@Table(name = "prix_base",
       uniqueConstraints = @UniqueConstraint(columnNames = {"id_type_place", "id_categorie_age"}))
public class PrixBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPrixBase;

    @ManyToOne
    @JoinColumn(name = "id_type_place", nullable = false)
    private TypePlace typePlace;

    @ManyToOne
    @JoinColumn(name = "id_categorie_age", nullable = false)
    private CategorieAge categorieAge;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal prix;

    // Constructors
    public PrixBase() {
    }

    public PrixBase(TypePlace typePlace, CategorieAge categorieAge, BigDecimal prix) {
        this.typePlace = typePlace;
        this.categorieAge = categorieAge;
        this.prix = prix;
    }

    // Getters & Setters
    public Long getIdPrixBase() {
        return idPrixBase;
    }

    public void setIdPrixBase(Long idPrixBase) {
        this.idPrixBase = idPrixBase;
    }

    public TypePlace getTypePlace() {
        return typePlace;
    }

    public void setTypePlace(TypePlace typePlace) {
        this.typePlace = typePlace;
    }

    public CategorieAge getCategorieAge() {
        return categorieAge;
    }

    public void setCategorieAge(CategorieAge categorieAge) {
        this.categorieAge = categorieAge;
    }

    public BigDecimal getPrix() {
        return prix;
    }

    public void setPrix(BigDecimal prix) {
        this.prix = prix;
    }

    @Override
    public String toString() {
        return "PrixBase{" +
                "idPrixBase=" + idPrixBase +
                ", typePlace=" + typePlace.getLibelle() +
                ", categorieAge=" + categorieAge.getLibelle() +
                ", prix=" + prix +
                '}';
    }
}
