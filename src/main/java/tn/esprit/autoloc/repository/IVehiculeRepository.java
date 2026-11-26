package tn.esprit.autoloc.repository;

import tn.esprit.autoloc.domain.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IVehiculeRepository
        extends JpaRepository<Vehicule, Long> {

    // Véhicules d'un contrat : Contrat -> Reservation -> Vehicule
    // (Vehicule ne connaît pas ses réservations, donc on écrit la requête JPQL)
    @Query("SELECT r.vehicule FROM Reservation r WHERE r.contrat.idContrat = :idContrat")
    List<Vehicule> findByIdContrat(@Param("idContrat") Long idContrat);

    // Véhicules d'une maintenance : requête générée à partir du nom
    // Vehicule.maintenances -> Maintenance.idMaintenance
    List<Vehicule> findByMaintenancesIdMaintenance(Long idMaintenance);
}
