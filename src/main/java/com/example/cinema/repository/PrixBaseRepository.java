package com.example.cinema.repository;

import com.example.cinema.model.PrixBase;
import com.example.cinema.model.TypePlace;
import com.example.cinema.model.CategorieAge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface PrixBaseRepository extends JpaRepository<PrixBase, Long> {
    Optional<PrixBase> findByTypePlaceAndCategorieAge(TypePlace typePlace, CategorieAge categorieAge);
    List<PrixBase> findByTypePlace(TypePlace typePlace);
    List<PrixBase> findByCategorieAge(CategorieAge categorieAge);
}
