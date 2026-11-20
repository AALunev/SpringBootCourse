package dev.lunev.reservation;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//Отвечает на HTTP запросы
@RestController
@RequestMapping("/reservation")//говорим spring boot что это обработчик http запросов
public class ReservationController {

    private final ReservationService reservationService;

    @Autowired
    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    public static final Logger log = LoggerFactory.getLogger(ReservationController.class);

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getReservationById(
            @PathVariable("id") Long id
    ) {
        log.info ("log called method getReservationById");
        return ResponseEntity.status(HttpStatus.OK)
                .body(reservationService.getReservationById(id));

    }

    @GetMapping()
    public ResponseEntity<List<Reservation>> getAllReservations() {
        log.info ("log called method getAllReservations");
        return ResponseEntity.ok(reservationService.findAllReservations());
    }

    @PostMapping()
    public ResponseEntity<Reservation> createReservation(
            @RequestBody Reservation reservationToCreate
            ) {
        log.info("Called createReservation method");
        return ResponseEntity.status(201)
//                .header("test-header", "123")
                .body(reservationService.createReservation(reservationToCreate));
//        return reservationService.createReservation(reservationToCreate);
    }

}
