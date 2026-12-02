package dev.lunev.reservation.reservations.availability;

import dev.lunev.reservation.reservations.ReservationRepository;
import dev.lunev.reservation.reservations.ReservationStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationAvailabilityService {
    private static final Logger log = LoggerFactory.getLogger(ReservationAvailabilityService.class);

    private final ReservationRepository repository;

    public ReservationAvailabilityService(ReservationRepository repository) {
        this.repository = repository;
    }
    public boolean isReservationAvailable(
            Long roomId,
            LocalDate startDate,
            LocalDate endDate
    ) {
        if(!endDate.isAfter(startDate)){
            throw new IllegalArgumentException("EndDate should be after StartDate");
        }

        List<Long> conflictingIds = repository.findConflictReservationIds(
                roomId,
                startDate,
                endDate,
                ReservationStatus.APPROVED
        );
        if(conflictingIds.isEmpty()) {
            return true;
        }
        log.info("Conflicting with: ids={}", conflictingIds);
        return false;
    }

}
