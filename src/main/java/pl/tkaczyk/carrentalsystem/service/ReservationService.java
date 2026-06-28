package pl.tkaczyk.carrentalsystem.service;

import pl.tkaczyk.carrentalsystem.model.Reservation;
import pl.tkaczyk.carrentalsystem.model.dto.ReservationDTO;

public interface ReservationService {
    Reservation makeReservation(ReservationDTO reservationDTO);
}
