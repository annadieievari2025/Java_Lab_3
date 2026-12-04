package org.example.dto.response;

public record MechanicResponse(
        Long id,
        String name,
        String phone,
        String specialization
) {}