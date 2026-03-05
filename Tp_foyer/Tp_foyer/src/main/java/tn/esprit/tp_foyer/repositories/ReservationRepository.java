package tn.esprit.tp_foyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tp_foyer.entity.Reservation;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, String> {
    List<Reservation> findByEstValide(boolean estValide);
    long countByEstValide(boolean estValide);
    boolean existsByIdReservation(String idReservation);
}

