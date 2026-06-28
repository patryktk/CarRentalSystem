package pl.tkaczyk.carrentalsystem.service;

import pl.tkaczyk.carrentalsystem.model.dto.CarDto;

public interface CarService {
    CarDto createCar(CarDto car);
}
