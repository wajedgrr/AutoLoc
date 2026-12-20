package tn.esprit.wajedguermessi4emiot3.Services;

import org.springframework.scheduling.annotation.Scheduled;
import tn.esprit.wajedguermessi4emiot3.Domain.CategorieVehicule;
import tn.esprit.wajedguermessi4emiot3.Domain.Vehicule;
import tn.esprit.wajedguermessi4emiot3.Web.DTO.VehiculeDto;
import tn.esprit.wajedguermessi4emiot3.Web.DTO.VehiculeRequestDto;

import java.math.BigDecimal;
import java.util.List;

public interface IvehiculeService {
    Vehicule createVehicule(Vehicule vehicule);
    Vehicule getVehiculeById(Long id);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getAllVehicules();
    Vehicule affectationvehiculeagence(Long id, Long id2);
    Vehicule affectationvehiculequipement(Long id, Long id2);
    Vehicule desaffectationvehiculeagence(Long id, Long id2);
    Vehicule desaffectationvehiculequipement(Long id, Long id2);
    Vehicule addvehicule_assigntoagence(Vehicule vehicule,Long id);
    Vehicule addvehicule_equipement_assigntoagence(Vehicule vehicule,Long id);
    //VehiculeDto toDTO(Vehicule vehicule);
    VehiculeDto getVehiculeDtoById(Long id);
    Vehicule createRequestDtoVehicule(VehiculeRequestDto vehiculeRequestDto);
    List<Vehicule> getVehiculeByCategorie(CategorieVehicule categorie);
    List<Vehicule> getByCategorieAndTarifJournalier(CategorieVehicule categorie, BigDecimal  min,BigDecimal  max);
    List<Vehicule> findByCategorieAndAgence_NomIgnoreCase(CategorieVehicule categorie, String nomAgence);
    List<Vehicule> rehercheParCategorieEtNomAgence(CategorieVehicule categorie, String nomAgence);
    void alert();
}