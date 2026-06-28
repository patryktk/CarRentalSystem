package pl.tkaczyk.carrentalsystem.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.tkaczyk.carrentalsystem.mapper.CarMapper;
import pl.tkaczyk.carrentalsystem.model.dto.CarDto;
import pl.tkaczyk.carrentalsystem.repository.CarRepository;
import pl.tkaczyk.carrentalsystem.service.CarService;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;
    private final CarMapper carMapper;

    @Override
    public CarDto createCar(CarDto car) {
        return carMapper.carToCarDto(carRepository.save(carMapper.carDtoToCar(car)));
    }
}
