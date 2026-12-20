package tn.esprit.wajedguermessi4emiot3.Services;

import tn.esprit.wajedguermessi4emiot3.Domain.Equipement;

import java.util.List;

public interface IequipementService
{
    Equipement createEquipement(Equipement equipement);
    Equipement getEquipementById(Long id);
    Equipement updateEquipement(Equipement equipement);
    void deleteEquipement(Long id);
    List<Equipement> getAllEquipements();
}
