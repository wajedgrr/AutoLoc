package tn.esprit.wajedguermessi4emiot3.Services.Impls;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.wajedguermessi4emiot3.Domain.*;
import tn.esprit.wajedguermessi4emiot3.Repositories.IagenceRepository;
import tn.esprit.wajedguermessi4emiot3.Repositories.IequipementRepository;
import tn.esprit.wajedguermessi4emiot3.Repositories.IvehiculeRepository;
import tn.esprit.wajedguermessi4emiot3.Services.IvehiculeService;
import tn.esprit.wajedguermessi4emiot3.Web.DTO.VehiculeDto;
import tn.esprit.wajedguermessi4emiot3.Web.DTO.VehiculeMapper;
import tn.esprit.wajedguermessi4emiot3.Web.DTO.VehiculeRequestDto;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@AllArgsConstructor
@Service
public class VehiculeService implements IvehiculeService {

    private IvehiculeRepository vehiculeRepository;
    private IagenceRepository agenceRepository;
    private IequipementRepository equipementRepository;
    private VehiculeMapper vehiculeMapper;

    @Override
    public Vehicule createVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getAllVehicules() {
        return vehiculeRepository.findAll();
    }

    // ---------- helpers ----------

    private Vehicule findVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable : " + id));
    }

    private Agence findAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agence introuvable : " + id));
    }

    private Equipement findEquipement(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable : " + id));
    }

    // ---------- affectations ----------

    @Override
    @Transactional
    public Vehicule affectationvehiculeagence(Long id, Long id2) {
        Vehicule vehicule = findVehicule(id);
        Agence agence = findAgence(id2);
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule affectationvehiculequipement(Long id, Long id2) {
        Vehicule vehicule = findVehicule(id);
        Equipement equipement = findEquipement(id2);
        if (!vehicule.getEquipements().contains(equipement)) {
            vehicule.getEquipements().add(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    // ---------- desaffectations ----------

    @Override
    @Transactional
    public Vehicule desaffectationvehiculeagence(Long id, Long id2) {
        Vehicule vehicule = findVehicule(id);
        Agence agence = findAgence(id2);
        // only remove it if the vehicule is really linked to THIS agence
        if (agence.equals(vehicule.getAgence())) {
            vehicule.setAgence(null);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule desaffectationvehiculequipement(Long id, Long id2) {
        Vehicule vehicule = findVehicule(id);
        Equipement equipement = findEquipement(id2);
        vehicule.getEquipements().remove(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule addvehicule_assigntoagence(Vehicule vehicule, Long id) {
        Agence agence = findAgence(id);
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule addvehicule_equipement_assigntoagence(Vehicule vehicule, Long id) {
        Agence agence = findAgence(id);
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    /*@Override
    public VehiculeDto toDTO(Vehicule vehicule) {
        VehiculeDto vehiculeDto = new VehiculeDto();
        vehiculeDto.setId(vehicule.getIdVehicule());
        vehiculeDto.setImmatriculation(vehicule.getImmatriculation());
        vehiculeDto.setMarque(vehicule.getMarque());
        vehiculeDto.setModele(vehicule.getModele());
        vehiculeDto.setCategorie(vehicule.getCategorie());
        vehiculeDto.setTarifJournalier(vehicule.getTarifJournalier());
        vehiculeDto.setNom(vehicule.getAgence().getNom());
        return vehiculeDto;
    }*/

    @Override
    public VehiculeDto getVehiculeDtoById(Long id) {
        Vehicule vehicule = findVehicule(id);
        return vehiculeMapper.toDto(vehicule);      // ← lowercase: the injected object
    }

    @Override
    public Vehicule createRequestDtoVehicule(VehiculeRequestDto vehiculeRequestDto) {
        Vehicule vehicule = vehiculeMapper.toEntity(vehiculeRequestDto);
        vehicule.setStatut(StatutVehicule.DISPONIBLE);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> getVehiculeByCategorie(CategorieVehicule categorie)
    {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> getByCategorieAndTarifJournalier(CategorieVehicule categorie, BigDecimal  min,BigDecimal max)
    {
        return vehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie,min,max);
    }

    @Override
    public List<Vehicule> findByCategorieAndAgence_NomIgnoreCase(CategorieVehicule categorie, String nomAgence) {
        return vehiculeRepository.findByCategorieAndAgence_NomIgnoreCase(categorie,nomAgence);
    }

    @Override
    public List<Vehicule> rehercheParCategorieEtNomAgence(CategorieVehicule categorie, String nomAgence) {
        return vehiculeRepository.rehercheParCategorieEtNomAgence(categorie,nomAgence);
    }

    @Scheduled(cron = "*/15 * * * * *")
    @Override
    public void alert()
    {
        log.info("Alert");
    }
}