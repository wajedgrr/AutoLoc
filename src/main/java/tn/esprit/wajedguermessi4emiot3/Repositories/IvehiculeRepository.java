package tn.esprit.wajedguermessi4emiot3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import tn.esprit.wajedguermessi4emiot3.Domain.CategorieVehicule;
import tn.esprit.wajedguermessi4emiot3.Domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IvehiculeRepository extends JpaRepository<Vehicule,Long>
{
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal  min,BigDecimal  max);
    //List<Vehicule> findByCategorieAndAgence_Nom(CategorieVehicule categorie, String nomAgence);
    List<Vehicule> findByCategorieAndAgence_NomIgnoreCase(CategorieVehicule categorie, String nomAgence);
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE v.categorie= :cat AND a.nom= :nomAgence")
    List<Vehicule> rehercheParCategorieEtNomAgence(@Param("cat") CategorieVehicule categorie, String nomAgence);
    //List<Vehicule> rehercheParCategorieEtNomAgence(CategorieVehicule cat, String nomAgence);
}
