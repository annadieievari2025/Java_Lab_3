
package org.example.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CarRequest(
        @NotBlank
        String vin,

        @NotBlank
        String brand,

        @NotBlank
        String model,

        @Positive
        int year,

        @NotNull
        Long ownerId
) {
}
