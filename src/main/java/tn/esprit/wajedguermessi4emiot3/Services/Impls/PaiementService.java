package tn.esprit.wajedguermessi4emiot3.Services.Impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.wajedguermessi4emiot3.Domain.Paiement;
import tn.esprit.wajedguermessi4emiot3.Repositories.IpaiementRepository;
import tn.esprit.wajedguermessi4emiot3.Services.IpaiementService;

import java.util.List;

@AllArgsConstructor
@Service
public class PaiementService implements IpaiementService
{
    private IpaiementRepository paiementRepository;

    @Override
    public Paiement createPaiement(Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @Override
    public Paiement getPaiementById(Long id) {
        return paiementRepository.findById(id).orElse(null);
    }

    @Override
    public Paiement updatePaiement(Paiement paiement) {
        return paiementRepository.save(paiement);
    }

    @Override
    public void deletePaiement(Long id) {
        paiementRepository.deleteById(id);
    }

    @Override
    public List<Paiement> getAllPaiements() {
        return paiementRepository.findAll();
    }
}
