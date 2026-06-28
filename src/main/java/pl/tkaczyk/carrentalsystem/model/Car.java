package pl.tkaczyk.carrentalsystem.model;

import jakarta.persistence.*;
import lombok.*;
import pl.tkaczyk.carrentalsystem.model.enums.CarType;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private CarType carType;
    private String brand;
    private String model;
}
