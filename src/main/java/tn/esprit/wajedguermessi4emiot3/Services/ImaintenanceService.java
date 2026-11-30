package tn.esprit.wajedguermessi4emiot3.Services;

import tn.esprit.wajedguermessi4emiot3.Domain.Maintenance;

import java.util.List;

public interface ImaintenanceService
{
    Maintenance createMaintenance(Maintenance maintenance);
    Maintenance getMaintenanceById(Long id);
    Maintenance updateMaintenance(Maintenance maintenance);
    void deleteMaintenance(Long id);
    List<Maintenance> getAllMaintenances();
}
