package com.example.cinema.repository;

import com.example.cinema.model.SocietePub;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SocietePubRepository extends JpaRepository<SocietePub, Long> {
    SocietePub findByNomSociete(String nomSociete);
}
