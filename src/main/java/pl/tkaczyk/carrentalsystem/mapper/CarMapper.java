package pl.tkaczyk.carrentalsystem.mapper;

import org.mapstruct.Mapper;
import pl.tkaczyk.carrentalsystem.model.Car;
import pl.tkaczyk.carrentalsystem.model.dto.CarDto;

@Mapper(componentModel = "spring")
public interface CarMapper {

    Car carDtoToCar(CarDto carDto);

    CarDto carToCarDto(Car car);
}
