package org.example.mapper;

import org.example.Mechanic;
import org.example.dto.request.MechanicRequest;
import org.example.dto.response.MechanicResponse;
import org.springframework.stereotype.Component;

@Component
public class MechanicMapper {

    public Mechanic toEntity(MechanicRequest request) {
        return new Mechanic(
                request.name(),
                request.phone(),
                request.specialization()
        );
    }

    public MechanicResponse toResponse(Mechanic mechanic) {
        return new MechanicResponse(
                mechanic.getId(),
                mechanic.getName(),
                mechanic.getPhone(),
                mechanic.getSpecialization()
        );
    }
}