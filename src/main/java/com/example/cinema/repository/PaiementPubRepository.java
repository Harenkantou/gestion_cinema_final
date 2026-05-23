package com.example.cinema.repository;

import com.example.cinema.model.PaiementPub;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface PaiementPubRepository extends JpaRepository<PaiementPub, Long> {

    // Trouver tous les paiements d'une société
    List<PaiementPub> findBySocietePub_IdSocietePub(Long idSocietePub);

    // Total des paiements pour une société
    @Query("SELECT COALESCE(SUM(p.montantPaye), 0) FROM PaiementPub p WHERE p.societePub.idSocietePub = :idSocietePub")
    BigDecimal totalPaiementsBySociete(@Param("idSocietePub") Long idSocietePub);

    // Total des coûts de diffusions pour une société
    @Query("SELECT COALESCE(SUM(d.coutApplique), 0) FROM DiffusionPub d WHERE d.publicite.societePub.idSocietePub = :idSocietePub")
    BigDecimal totalCoutsBySociete(@Param("idSocietePub") Long idSocietePub);

    // Reste à payer pour une société
    @Query("SELECT COALESCE(SUM(d.coutApplique), 0) - COALESCE((SELECT SUM(p.montantPaye) FROM PaiementPub p WHERE p.societePub.idSocietePub = :idSocietePub), 0) FROM DiffusionPub d WHERE d.publicite.societePub.idSocietePub = :idSocietePub")
    BigDecimal resteAPayer(@Param("idSocietePub") Long idSocietePub);

    // Total des paiements GLOBAL (toutes sociétés)
    @Query("SELECT COALESCE(SUM(p.montantPaye), 0) FROM PaiementPub p")
    BigDecimal getTotalPaiementsGlobal();

    // Total des coûts de diffusions GLOBAL (toutes sociétés)
    @Query("SELECT COALESCE(SUM(d.coutApplique), 0) FROM DiffusionPub d")
    BigDecimal getTotalCoutsGlobal();

    // Reste à payer GLOBAL (coûts publicités - montant payé)
    @Query("SELECT COALESCE(SUM(d.coutApplique), 0) - COALESCE((SELECT SUM(p.montantPaye) FROM PaiementPub p), 0) FROM DiffusionPub d")
    BigDecimal getResteAPaerGlobal();

    // Total des coûts PUBLICITÉS GLOBAL (somme des coûts des diffusions)
    @Query("SELECT COALESCE(SUM(d.coutApplique), 0) FROM DiffusionPub d")
    BigDecimal getTotalCoutsPublicitesGlobal();
}
