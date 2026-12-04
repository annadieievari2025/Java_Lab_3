
package org.example.mapper;

import org.example.Car;
import org.example.Client;
import org.example.dto.request.CarRequest;
import org.example.dto.response.CarResponse;
import org.springframework.stereotype.Component;

@Component
public class CarMapper {

    public Car toEntity(CarRequest request, Client owner) {
        return new Car(
                request.vin(),
                request.brand(),
                request.model(),
                request.year(),
                owner
        );
    }

    public CarResponse toResponse(Car car) {
        return new CarResponse(
                car.getVin(),
                car.getBrand(),
                car.getModel(),
                car.getYear(),
                car.getOwner().getId(),
                car.getOwner().getName()
        );
    }
}
