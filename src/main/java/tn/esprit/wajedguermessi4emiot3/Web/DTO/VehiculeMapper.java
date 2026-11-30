package tn.esprit.wajedguermessi4emiot3.Web.DTO;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.wajedguermessi4emiot3.Domain.Vehicule;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "immatriculation", source = "immatriculation")
    @Mapping(target = "marque", source = "marque")
    @Mapping(target = "modele", source = "modele")
    @Mapping(target = "categorie", source = "categorie")
    @Mapping(target = "tarifJournalier", source = "tarifJournalier")
    @Mapping(target = "nom", source = "agence.nom")
    VehiculeDto toDto(Vehicule vehicule);
}