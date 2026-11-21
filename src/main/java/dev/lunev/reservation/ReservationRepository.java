package dev.lunev.reservation;

import jakarta.persistence.Column;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ReservationRepository extends JpaRepository<ReservationEntity, Long> {


}
