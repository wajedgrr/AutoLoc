package tn.esprit.wajedguermessi4emiot3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.wajedguermessi4emiot3.Domain.Contrat;
import tn.esprit.wajedguermessi4emiot3.Services.IcontratService;

import java.util.List;

@Tag(name = "contrat", description = "Gestion des contrats")
@RequiredArgsConstructor
@RestController
@RequestMapping("contrat")
public class ContratRestController
{
    private final IcontratService contratService;

    @Operation(summary = "afficher la liste des contrats")
    @GetMapping
    public List<Contrat> findAll()
    {
        return contratService.getAllContrats();
    }

    @Operation(summary = "afficher un contrat selon id")
    @GetMapping("/{id}")
    public Contrat findById(@PathVariable Long id)
    {
        return contratService.getContratById(id);
    }

    @Operation(summary = "ajouter un contrat")
    @PostMapping
    public Contrat create(@RequestBody Contrat contrat)
    {
        return contratService.createContrat(contrat);
    }

    @Operation(summary = "modifier un contrat")
    @PutMapping
    public Contrat update(@RequestBody Contrat contrat)
    {
        return contratService.updateContrat(contrat);
    }

    @Operation(summary = "supprimer un contrat selon id")
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id)
    {
        contratService.deleteContrat(id);
    }
}
