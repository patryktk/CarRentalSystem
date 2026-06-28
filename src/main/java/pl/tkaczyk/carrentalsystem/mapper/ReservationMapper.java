package pl.tkaczyk.carrentalsystem.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pl.tkaczyk.carrentalsystem.model.Car;
import pl.tkaczyk.carrentalsystem.model.Reservation;
import pl.tkaczyk.carrentalsystem.model.dto.ReservationDTO;

import java.time.LocalDateTime;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(target = "car", source = "selectedCar")
    @Mapping(target = "endReservationDate", source = "reservationEndDate")
    @Mapping(target = "startReservationDate", source = "reservationDTO.reservationStartDate")
    @Mapping(target = "id", ignore = true)
    Reservation reservationDtoToReservation(ReservationDTO reservationDTO,
            Car selectedCar,
            LocalDateTime reservationEndDate
    );
}
