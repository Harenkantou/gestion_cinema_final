package com.example.cinema.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "societes_pub")
public class SocietePub {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSocietePub;

    @Column(unique = true, nullable = false)
    private String nomSociete;

    private String contactEmail;

    @Column(columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

    public SocietePub() {}

    public SocietePub(String nomSociete, String contactEmail) {
        this.nomSociete = nomSociete;
        this.contactEmail = contactEmail;
        this.createdAt = LocalDateTime.now();
    }

    public Long getIdSocietePub() {
        return idSocietePub;
    }

    public void setIdSocietePub(Long idSocietePub) {
        this.idSocietePub = idSocietePub;
    }

    public String getNomSociete() {
        return nomSociete;
    }

    public void setNomSociete(String nomSociete) {
        this.nomSociete = nomSociete;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
