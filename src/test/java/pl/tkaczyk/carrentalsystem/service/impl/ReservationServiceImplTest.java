package pl.tkaczyk.carrentalsystem.service.impl;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.tkaczyk.carrentalsystem.exceptions.CarNotAvailableException;
import pl.tkaczyk.carrentalsystem.exceptions.CarNotFoundException;
import pl.tkaczyk.carrentalsystem.mapper.ReservationMapper;
import pl.tkaczyk.carrentalsystem.model.Car;
import pl.tkaczyk.carrentalsystem.model.enums.CarType;
import pl.tkaczyk.carrentalsystem.model.Reservation;
import pl.tkaczyk.carrentalsystem.model.dto.ReservationDTO;
import pl.tkaczyk.carrentalsystem.repository.CarRepository;
import pl.tkaczyk.carrentalsystem.repository.ReservationRepository;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReservationServiceImplTest {

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private CarRepository carRepository;

    @Mock
    private ReservationMapper reservationMapper;

    @InjectMocks
    private ReservationServiceImpl reservationService;

    @Test
    @DisplayName("Should make reservation when car is available")
    public void shouldMakeReservationWhenCarISAvailable() {
        Car car = Car.builder().id(1L).carType(CarType.SUV).brand("Honda").model("Civic").build();
        Car car2 = Car.builder().id(2L).carType(CarType.SUV).brand("Ford").model("Kuga").build();
        List<Car> carList = List.of(car, car2);

        ReservationDTO reservationDTO = new ReservationDTO(
                CarType.SUV, "Jan", "Kowalski", "jkowalaski@gmail.com",
                LocalDateTime.now(), 5L);

        LocalDateTime reservationEndDate = reservationDTO.reservationStartDate()
                .plusDays(reservationDTO.numberOfReservationDays());

        Reservation build = Reservation.builder()
                .email("jkowalaski@gmail.com")
                .firstName("Jan")
                .lastName("Kowalski")
                .car(car2)
                .startReservationDate(reservationDTO.reservationStartDate())
                .endReservationDate(reservationEndDate)
                .build();

        when(carRepository.findCarsByCarType(CarType.SUV)).thenReturn(carList);

        when(reservationRepository.findCarIdsWithActiveReservations(
                reservationDTO.reservationStartDate(),
                reservationEndDate)).thenReturn(List.of(1L));

        when(reservationRepository.save(any(Reservation.class))).thenReturn(build);

        when(reservationMapper.reservationDtoToReservation(
                any(ReservationDTO.class),
                any(Car.class),
                any(LocalDateTime.class))).thenReturn(build);

        Reservation reservation = reservationService.makeReservation(reservationDTO);

        Mockito.verify(reservationRepository).save(any(Reservation.class));

        assertEquals(reservation, build);
        Assertions.assertThat(reservation.getCar().getCarType()).isEqualTo(CarType.SUV);
        Assertions.assertThat(reservation.getCar().getBrand()).isEqualTo("Ford");
        Assertions.assertThat(reservation.getCar().getModel()).isEqualTo("Kuga");
        Assertions.assertThat(reservation.getEmail()).isEqualTo("jkowalaski@gmail.com");
        Assertions.assertThat(reservation.getFirstName()).isEqualTo("Jan");
        Assertions.assertThat(reservation.getLastName()).isEqualTo("Kowalski");

    }

    @Test
    @DisplayName("Should make reservation when car is available and there is no reservations")
    public void shouldMakeReservationWhenCarISAvailableAndThereIsNoReservations() {
        Car car = Car.builder().id(1L).carType(CarType.SUV).brand("Honda").model("Civic").build();
        List<Car> carList = List.of(car);

        ReservationDTO reservationDTO = new ReservationDTO(
                CarType.SUV, "Jan", "Kowalski", "jkowalaski@gmail.com",
                LocalDateTime.now(), 5L);

        LocalDateTime reservationEndDate = reservationDTO.reservationStartDate()
                .plusDays(reservationDTO.numberOfReservationDays());

        Reservation build = Reservation.builder()
                .email("jkowalaski@gmail.com")
                .firstName("Jan")
                .lastName("Kowalski")
                .car(car)
                .startReservationDate(reservationDTO.reservationStartDate())
                .endReservationDate(reservationEndDate)
                .build();

        when(carRepository.findCarsByCarType(CarType.SUV)).thenReturn(carList);

        when(reservationRepository.findCarIdsWithActiveReservations(
                reservationDTO.reservationStartDate(),
                reservationEndDate)).thenReturn(List.of());

        when(reservationRepository.save(any(Reservation.class))).thenReturn(build);

        when(reservationMapper.reservationDtoToReservation(
                any(ReservationDTO.class),
                any(Car.class),
                any(LocalDateTime.class))).thenReturn(build);

        Reservation reservation = reservationService.makeReservation(reservationDTO);

        Mockito.verify(reservationRepository).save(any(Reservation.class));

        assertEquals(reservation, build);
        Assertions.assertThat(reservation.getCar().getCarType()).isEqualTo(CarType.SUV);
        Assertions.assertThat(reservation.getCar().getBrand()).isEqualTo("Honda");
        Assertions.assertThat(reservation.getCar().getModel()).isEqualTo("Civic");
        Assertions.assertThat(reservation.getEmail()).isEqualTo("jkowalaski@gmail.com");
        Assertions.assertThat(reservation.getFirstName()).isEqualTo("Jan");
        Assertions.assertThat(reservation.getLastName()).isEqualTo("Kowalski");
    }

    @Test
    @DisplayName("Should throw exception when car is not available")
    public void shouldThrowExceptionWhenCarIsNotAvailable() {
        Car car = Car.builder().id(1L).carType(CarType.SUV).brand("Honda").model("Civic").build();
        List<Car> carList = List.of(car);

        ReservationDTO reservationDTO = new ReservationDTO(
                CarType.SUV, "Jan", "Kowalski", "jkowalaski@gmail.com",
                LocalDateTime.now(), 5L);

        LocalDateTime reservationEndDate = reservationDTO.reservationStartDate()
                .plusDays(reservationDTO.numberOfReservationDays());

        when(carRepository.findCarsByCarType(CarType.SUV)).thenReturn(carList);

        when(reservationRepository.findCarIdsWithActiveReservations(
                reservationDTO.reservationStartDate(),
                reservationEndDate)).thenReturn(List.of(1L));


        assertThrows(CarNotAvailableException.class, () -> reservationService.makeReservation(reservationDTO));

        Mockito.verify(reservationRepository, Mockito.never()).save(any(Reservation.class));
    }

    @Test
    @DisplayName("Should not make reservation when car is not found")
    public void shouldNotMakeReservationWhenCarIsNotFound() {
        when(carRepository.findCarsByCarType(CarType.SUV)).thenReturn(List.of());

        ReservationDTO reservationDTO = new ReservationDTO(
                CarType.SUV, "Jan", "Kowalski", "jkowalaski@gmail.com",
                LocalDateTime.now(), 5L);

        assertThrows(CarNotFoundException.class, () -> reservationService.makeReservation(reservationDTO));

        Mockito.verify(reservationRepository, Mockito.never()).save(any(Reservation.class));

    }
}