package tn.esprit.wajedguermessi4emiot3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.wajedguermessi4emiot3.Domain.Vehicule;
import tn.esprit.wajedguermessi4emiot3.Services.IvehiculeService;
import tn.esprit.wajedguermessi4emiot3.Web.DTO.VehiculeDto;

import java.util.List;

@Tag(name = "vehicule", description = "Gestion vehicule")
@RequiredArgsConstructor
@RestController
@RequestMapping("/vehicule")
public class VehiculeRestController {

    private final IvehiculeService vehiculeService;

    @Operation(summary = "ajouter un vehicule")
    @PostMapping
    public Vehicule createVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.createVehicule(vehicule);
    }

    @Operation(summary = "afficher un vehicule selon id")
    @GetMapping("/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @Operation(summary = "modifier un vehicule")
    @PutMapping
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @Operation(summary = "supprimer un vehicule")
    @DeleteMapping("/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @Operation(summary = "afficher la liste des vehicules")
    @GetMapping
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.getAllVehicules();
    }

    @Operation(summary = "affecter une agence a un vehicule")
    @PutMapping("/{id}/assign/agence/{id2}")
    public Vehicule affectationvehiculeagence(@PathVariable Long id, @PathVariable Long id2) {
        return vehiculeService.affectationvehiculeagence(id, id2);
    }

    @Operation(summary = "affecter un equipement a un vehicule")
    @PutMapping("/{id}/assign/equipement/{id2}")
    public Vehicule affectationvehiculequipement(@PathVariable Long id, @PathVariable Long id2) {
        return vehiculeService.affectationvehiculequipement(id, id2);
    }

    @Operation(summary = "desaffecter une agence a un vehicule")
    @PutMapping("/{id}/unassign/agence/{id2}")
    public Vehicule desaffectationvehiculeagence(@PathVariable Long id, @PathVariable Long id2) {
        return vehiculeService.desaffectationvehiculeagence(id, id2);
    }

    @Operation(summary = "desaffecter un equipement a un vehicule")
    @PutMapping("/{id}/unassign/equipement/{id2}")
    public Vehicule desaffectationvehiculequipement(@PathVariable Long id, @PathVariable Long id2) {
        return vehiculeService.desaffectationvehiculequipement(id, id2);
    }

    @Operation(summary = "ajouter un vehicule et affecter une agence a cet vehicule")
    @PostMapping("/addvehicule_and_assign/{id}")
    public Vehicule addvehicule_assigntoagence(@RequestBody Vehicule vehicule, @PathVariable Long id)
    {
        return vehiculeService.addvehicule_assigntoagence(vehicule,id);
    }

    @Operation(summary = "ajouter un vehicule et les equipement et affecter une agence a cet vehicule")
    @PostMapping("/addvehicule_equipement_and_assign/{id}")
    public Vehicule addvehicule_equipement_assigntoagence(@RequestBody Vehicule vehicule, @PathVariable Long id)
    {
        return vehiculeService.addvehicule_equipement_assigntoagence(vehicule,id);
    }

    @Operation(summary = "afficher un vehiculeDTO selon id")
    @GetMapping("/dto/{id}")
    public VehiculeDto getVehiculeDtoById(@PathVariable Long id) {
        return vehiculeService.getVehiculeDtoById(id);
    }

}