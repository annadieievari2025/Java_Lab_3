
package org.example.dto.response;

public record CarResponse(
        String vin,
        String brand,
        String model,
        int year,
        Long ownerId,
        String ownerName
) {
}
