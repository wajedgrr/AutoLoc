package tn.esprit.wajedguermessi4emiot3.Services;

import tn.esprit.wajedguermessi4emiot3.Domain.Client;

import java.util.List;

public interface IclientService
{
    Client createClient(Client client);
    Client getClientById(Long id);
    Client updateClient(Client client);
    void deleteClient(Long id);
    List<Client> getAllClients();
}
