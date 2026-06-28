package pl.tkaczyk.carrentalsystem.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import pl.tkaczyk.carrentalsystem.model.enums.CarType;

import java.time.LocalDateTime;


public record ReservationDTO(
        @NotNull(message = "Car type cannot be empty")
        CarType carType,
        @NotNull(message = "First name cannot be empty")
        String firstName,
        @NotNull(message = "Last name cannot be empty")
        String lastName,
        @Email(message = "Email is not valid")
        @NotNull(message = "Email cannot be empty")
        String email,
        @NotNull(message = "Reservation start date cannot be empty")
        LocalDateTime reservationStartDate,
        @NotNull(message = "Number of reservation days cannot be empty")
        Long numberOfReservationDays
) {
}
