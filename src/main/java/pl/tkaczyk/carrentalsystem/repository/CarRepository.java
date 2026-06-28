package pl.tkaczyk.carrentalsystem.repository;

import org.springframework.data.repository.CrudRepository;
import pl.tkaczyk.carrentalsystem.model.Car;
import pl.tkaczyk.carrentalsystem.model.enums.CarType;

import java.util.List;

public interface CarRepository extends CrudRepository<Car, Long> {
    List<Car> findCarsByCarType(CarType carType);
}
