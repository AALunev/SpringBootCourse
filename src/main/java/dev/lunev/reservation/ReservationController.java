package dev.lunev.reservation;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//Отвечает на HTTP запросы
@RestController //говорим spring boot что это обработчик http запросов
public class ReservationController {

    private final ReservationService reservationService;

    @Autowired
    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    public static final Logger log = LoggerFactory.getLogger(ReservationController.class);

    @GetMapping("/{id}")
    public Reservation getReservationById(
            @PathVariable("id") Long id
    ) {
        log.info ("log called method getReservationById");
        return reservationService.getReservationById(id);

    }

    @GetMapping()
    public List<Reservation> getAllReservations() {
        log.info ("log called method getAllReservations");
        return reservationService.findAllReservations();

    }

    @PostMapping
    public Reservation createReservation(
            @RequestBody Reservation reservationToCreate
            ) {
        log.info("Called createReservation method");
        return reservationService.createReservation(reservationToCreate);
    }

}
