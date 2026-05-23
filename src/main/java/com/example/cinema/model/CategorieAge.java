package com.example.cinema.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "categories_age")
public class CategorieAge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCategorieAge;

    @Column(nullable = false, unique = true, length = 50)
    private String libelle; // Enfant, Ado, Adulte

    // Constructors
    public CategorieAge() {
    }

    public CategorieAge(String libelle) {
        this.libelle = libelle;
    }

    // Getters & Setters
    public Long getIdCategorieAge() {
        return idCategorieAge;
    }

    public void setIdCategorieAge(Long idCategorieAge) {
        this.idCategorieAge = idCategorieAge;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    @Override
    public String toString() {
        return "CategorieAge{" +
                "idCategorieAge=" + idCategorieAge +
                ", libelle='" + libelle + '\'' +
                '}';
    }
}
