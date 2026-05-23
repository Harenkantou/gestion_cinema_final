package com.example.cinema.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cinema.model.Billet;
import com.example.cinema.model.Client;
import com.example.cinema.model.Place;
import com.example.cinema.model.Seance;

@Repository
public interface BilletRepository extends JpaRepository<Billet, Long> {
    
    List<Billet> findByClient(Client client);
    
    List<Billet> findBySeance(Seance seance);
    
    Optional<Billet> findBySeanceAndPlace(Seance seance, Place place);
}
