package tn.esprit.wajedguermessi4emiot3.Services.Impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.wajedguermessi4emiot3.Domain.Maintenance;
import tn.esprit.wajedguermessi4emiot3.Repositories.ImaintenanceRepository;
import tn.esprit.wajedguermessi4emiot3.Services.ImaintenanceService;

import java.util.List;

@AllArgsConstructor
@Service
public class MaintenanceService implements ImaintenanceService
{
    private ImaintenanceRepository maintenanceRepository;

    @Override
    public Maintenance createMaintenance(Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public Maintenance getMaintenanceById(Long id) {
        return maintenanceRepository.findById(id).orElse(null);
    }

    @Override
    public Maintenance updateMaintenance(Maintenance maintenance) {
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public void deleteMaintenance(Long id) {
        maintenanceRepository.deleteById(id);
    }

    @Override
    public List<Maintenance> getAllMaintenances() {
        return maintenanceRepository.findAll();
    }
}
