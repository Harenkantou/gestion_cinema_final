package com.example.cinema.repository;

import com.example.cinema.model.Publicite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PubliciteRepository extends JpaRepository<Publicite, Long> {
    List<Publicite> findBySocietePub_IdSocietePub(Long idSocietePub);
}
