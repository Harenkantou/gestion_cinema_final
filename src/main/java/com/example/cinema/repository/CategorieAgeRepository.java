package com.example.cinema.repository;

import com.example.cinema.model.CategorieAge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategorieAgeRepository extends JpaRepository<CategorieAge, Long> {
    Optional<CategorieAge> findByLibelle(String libelle);
}
