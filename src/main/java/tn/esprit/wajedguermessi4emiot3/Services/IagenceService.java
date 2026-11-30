package tn.esprit.wajedguermessi4emiot3.Services;

import tn.esprit.wajedguermessi4emiot3.Domain.Agence;

import java.util.List;

public interface IagenceService
{
    Agence createAgence(Agence agence);
    Agence getAgenceById(Long id);
    Agence updateAgence(Agence agence);
    void deleteAgence(Long id);
    List<Agence> getAllAgences();
}
