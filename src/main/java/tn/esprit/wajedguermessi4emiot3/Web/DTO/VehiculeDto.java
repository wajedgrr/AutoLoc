package tn.esprit.wajedguermessi4emiot3.Web.DTO;

import lombok.Getter;
import lombok.Setter;
import tn.esprit.wajedguermessi4emiot3.Domain.CategorieVehicule;

import java.math.BigDecimal;

@Getter
@Setter
public class VehiculeDto
{
    String immatriculation;
    String marque;
    String modele;
    CategorieVehicule categorie;
    BigDecimal tarifJournalier;
    String nom;

}
