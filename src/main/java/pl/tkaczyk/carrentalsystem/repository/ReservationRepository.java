package pl.tkaczyk.carrentalsystem.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import pl.tkaczyk.carrentalsystem.model.Reservation;

import java.time.LocalDateTime;
import java.util.List;


public interface ReservationRepository extends CrudRepository<Reservation, Long> {


    @Query("SELECT r.car.id from Reservation r " +
            "WHERE (:startReservationDate <= r.endReservationDate AND :endReservationDate >= r.startReservationDate)")
    List<Long> findCarIdsWithActiveReservations(
            @Param("startReservationDate") LocalDateTime startReservationDate,
            @Param("endReservationDate") LocalDateTime endReservationDate
    );
}
