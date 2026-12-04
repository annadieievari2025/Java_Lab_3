
package org.example.dto.request;

import jakarta.validation.constraints.NotBlank;

public record ClientRequest(
        @NotBlank
        String name,

        String phone
) {
}
