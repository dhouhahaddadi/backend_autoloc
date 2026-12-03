package tn.esprit.autoloc.repository;

import tn.esprit.autoloc.domain.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IMaintenanceRepository
        extends JpaRepository<Maintenance, Long> {

    // Atelier 7 - Maintenances d'un véhicule (mots-clés) :
    // Maintenance.vehicule -> Vehicule.idVehicule
    List<Maintenance> findByVehiculeIdVehicule(Long idVehicule);

    // Atelier 8 - Maintenances d'un véhicule en JPQL
    // m.vehicule.idVehicule : on suit l'attribut vehicule de Maintenance
    @Query("SELECT m FROM Maintenance m WHERE m.vehicule.idVehicule = :idVehicule")
    List<Maintenance> findMaintenancesByIdVehiculeJPQL(@Param("idVehicule") Long idVehicule);
}
