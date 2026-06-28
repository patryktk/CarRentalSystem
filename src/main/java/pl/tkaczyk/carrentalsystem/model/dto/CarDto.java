package pl.tkaczyk.carrentalsystem.model.dto;

import pl.tkaczyk.carrentalsystem.model.enums.CarType;

public record CarDto(CarType carType, String brand, String model) {
}
