package com.example.cinema.repository;

import com.example.cinema.model.CoutPub;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface CoutPubRepository extends JpaRepository<CoutPub, Long> {
    List<CoutPub> findByPublicite_IdPubliciteOrderByDateDebutDesc(Long idPublicite);
}
