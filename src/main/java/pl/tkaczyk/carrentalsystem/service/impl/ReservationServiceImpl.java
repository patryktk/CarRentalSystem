package pl.tkaczyk.carrentalsystem.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.tkaczyk.carrentalsystem.exceptions.CarNotAvailableException;
import pl.tkaczyk.carrentalsystem.exceptions.CarNotFoundException;
import pl.tkaczyk.carrentalsystem.mapper.ReservationMapper;
import pl.tkaczyk.carrentalsystem.model.Car;
import pl.tkaczyk.carrentalsystem.model.Reservation;
import pl.tkaczyk.carrentalsystem.model.dto.ReservationDTO;
import pl.tkaczyk.carrentalsystem.repository.CarRepository;
import pl.tkaczyk.carrentalsystem.repository.ReservationRepository;
import pl.tkaczyk.carrentalsystem.service.ReservationService;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;
    private final CarRepository carRepository;
    private final ReservationMapper reservationMapper;


    @Override
    @Transactional
    public Reservation makeReservation(ReservationDTO reservationDTO) {
        LocalDateTime reservationEndDate = reservationDTO.reservationStartDate()
                .plusDays(reservationDTO.numberOfReservationDays());
        Reservation reservation = reservationMapper.reservationDtoToReservation(
                reservationDTO,
                findAvailableCar(reservationDTO, reservationEndDate),
                reservationEndDate);

        return reservationRepository.save(reservation);

    }

    private Car findAvailableCar(ReservationDTO reservationDTO, LocalDateTime reservationEndDate) {
        List<Car> carList = carRepository.findCarsByCarType(reservationDTO.carType());
        if (carList.isEmpty()) {
            throw new CarNotFoundException("Car of type " + reservationDTO.carType() + " not found");
        }

        List<Long> reservedCarIdInDates = reservationRepository.findCarIdsWithActiveReservations(
                reservationDTO.reservationStartDate(),
                reservationEndDate);
        if(reservedCarIdInDates.isEmpty()) {
            return carList.getFirst();
        }
        Set<Long> reservedIds = new HashSet<>(reservedCarIdInDates);
        return carList.stream()
                .filter(car -> !reservedIds.contains(car.getId()))
                .findFirst()
                .orElseThrow(() -> new CarNotAvailableException("No available car of type " + reservationDTO.carType() + " for given dates"));

    }
}
