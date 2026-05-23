package com.example.cinema.repository;

import com.example.cinema.model.DiffusionPub;
import com.example.cinema.model.Seance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface DiffusionPubRepository extends JpaRepository<DiffusionPub, Long> {
    List<DiffusionPub> findByPublicite_IdPublicite(Long idPublicite);
    
    List<DiffusionPub> findByPublicite_SocietePub_IdSocietePub(Long idSocietePub);
    
    List<DiffusionPub> findBySeance(Seance seance);

    @Query("SELECT COALESCE(SUM(dp.coutApplique), 0) FROM DiffusionPub dp " +
           "WHERE YEAR(dp.dateDiffusion) = :annee AND MONTH(dp.dateDiffusion) = :mois")
    BigDecimal calculerCAPubMois(@Param("annee") int annee, @Param("mois") int mois);

    @Query("SELECT COALESCE(SUM(dp.coutApplique), 0) FROM DiffusionPub dp " +
           "WHERE dp.publicite.societePub.idSocietePub = :idSocietePub " +
           "AND YEAR(dp.dateDiffusion) = :annee AND MONTH(dp.dateDiffusion) = :mois")
    BigDecimal calculerCAPubParSocieteMois(@Param("idSocietePub") Long idSocietePub,
                                          @Param("annee") int annee,
                                          @Param("mois") int mois);

    @Query("SELECT COUNT(dp) FROM DiffusionPub dp " +
           "WHERE dp.publicite.societePub.idSocietePub = :idSocietePub " +
           "AND YEAR(dp.dateDiffusion) = :annee AND MONTH(dp.dateDiffusion) = :mois")
    Long countDiffusionsByParSocieteMois(@Param("idSocietePub") Long idSocietePub,
                                        @Param("annee") int annee,
                                        @Param("mois") int mois);

    @Query("SELECT COALESCE(SUM(dp.coutApplique), 0) FROM DiffusionPub dp " +
           "WHERE dp.publicite.societePub.idSocietePub = :idSocietePub")
    BigDecimal totalCoutsBySociete(@Param("idSocietePub") Long idSocietePub);
}
