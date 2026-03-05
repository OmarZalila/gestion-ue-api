package tn.esprit.tp_foyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tp_foyer.entity.Universite;

import java.util.List;

@Repository
public interface UniversiteRepository extends JpaRepository<Universite, Long> {
    List<Universite> findByNomUniversite(String nomUniversite);
    boolean existsByNomUniversite(String nomUniversite);
    long countByAdresseContaining(String adresse);
}