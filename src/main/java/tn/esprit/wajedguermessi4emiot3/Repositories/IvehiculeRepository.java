package tn.esprit.wajedguermessi4emiot3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import tn.esprit.wajedguermessi4emiot3.Domain.Vehicule;

public interface IvehiculeRepository extends JpaRepository<Vehicule,Long>
{

}
