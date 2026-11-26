package tn.esprit.autoloc.repository;

import tn.esprit.autoloc.domain.Contrat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IContratRepository
        extends JpaRepository<Contrat, Long> {

    // Contrats d'un véhicule : requête générée à partir du nom
    // Contrat.reservation -> Reservation.vehicule -> Vehicule.idVehicule
    List<Contrat> findByReservationVehiculeIdVehicule(Long idVehicule);
}
