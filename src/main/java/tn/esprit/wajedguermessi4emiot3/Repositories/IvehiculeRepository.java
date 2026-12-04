package tn.esprit.wajedguermessi4emiot3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import tn.esprit.wajedguermessi4emiot3.Domain.CategorieVehicule;
import tn.esprit.wajedguermessi4emiot3.Domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IvehiculeRepository extends JpaRepository<Vehicule,Long>
{
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal  min,BigDecimal  max);
    List<Vehicule> findByCategorieAndAgence_Nom(CategorieVehicule categorie, String nomAgence);

}
