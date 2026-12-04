package tn.esprit.wajedguermessi4emiot3.Web.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import tn.esprit.wajedguermessi4emiot3.Domain.CategorieVehicule;

import java.math.BigDecimal;

@Getter
@Setter
public class VehiculeRequestDto
{
    @NotBlank(message = "Immatriculation ne dois pas etre vide")
    @Size(min = 9, max = 9)
    String immatriculation;
    String marque;
    String modele;
    CategorieVehicule categorie;
    BigDecimal tarifJournalier;
}
