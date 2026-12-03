package tn.esprit.autoloc.repository;

import tn.esprit.autoloc.domain.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IVehiculeRepository
        extends JpaRepository<Vehicule, Long> {

    // Atelier 7 - Véhicules d'un contrat (mots-clés) :
    // Vehicule.reservations -> Reservation.contrat -> Contrat.idContrat
    List<Vehicule> findByReservationsContratIdContrat(Long idContrat);

    // Atelier 8 - Véhicules d'une maintenance en JPQL
    // On écrit les noms des CLASSES et ATTRIBUTS Java (Maintenance, vehicule, idMaintenance).
    // On part de Maintenance car seule Maintenance connaît son véhicule (diagramme).
    @Query("SELECT m.vehicule FROM Maintenance m WHERE m.idMaintenance = :idMaintenance")
    List<Vehicule> findVehiculesByIdMaintenanceJPQL(@Param("idMaintenance") Long idMaintenance);

    // Atelier 8 - Véhicules d'une maintenance en SQL natif
    // On écrit les noms des TABLES et COLONNES MySQL (vehicule, maintenance, id_vehicule...).
    // nativeQuery = true : la requête est envoyée telle quelle à MySQL.
    @Query(value = "SELECT v.* FROM vehicule v "
            + "JOIN maintenance m ON m.vehicule_id_vehicule = v.id_vehicule "
            + "WHERE m.id_maintenance = :idMaintenance",
            nativeQuery = true)
    List<Vehicule> findVehiculesByIdMaintenanceSQL(@Param("idMaintenance") Long idMaintenance);
}
