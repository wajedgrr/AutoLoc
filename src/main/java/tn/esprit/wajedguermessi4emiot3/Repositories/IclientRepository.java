package tn.esprit.wajedguermessi4emiot3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.wajedguermessi4emiot3.Domain.Client;

public interface IclientRepository extends JpaRepository<Client,Long>
{

}
