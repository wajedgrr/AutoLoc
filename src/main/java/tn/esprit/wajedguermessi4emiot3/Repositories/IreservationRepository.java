package tn.esprit.wajedguermessi4emiot3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.wajedguermessi4emiot3.Domain.Reservation;

public interface IreservationRepository extends JpaRepository<Reservation,Long> {
}
