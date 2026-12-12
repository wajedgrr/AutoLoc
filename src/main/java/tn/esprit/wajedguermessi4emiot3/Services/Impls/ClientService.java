package tn.esprit.wajedguermessi4emiot3.Services.Impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.wajedguermessi4emiot3.Domain.Client;
import tn.esprit.wajedguermessi4emiot3.Repositories.IclientRepository;
import tn.esprit.wajedguermessi4emiot3.Services.IclientService;

import java.util.List;

@AllArgsConstructor
@Service
public class ClientService implements IclientService
{
    private IclientRepository clientRepository;

    @Override
    public Client createClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client getClientById(Long id) {
        // TEST TP03 : à supprimer après le test
        if (true) throw new RuntimeException("Test exception");
        return clientRepository.findById(id).orElse(null);
    }

    @Override
    public Client updateClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }

    @Override
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }
}
