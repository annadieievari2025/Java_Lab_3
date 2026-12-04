
package org.example.dto.response;

import java.math.BigDecimal;

public record JobResponse(
        Long id,
        String description,
        BigDecimal cost,
        boolean done
) {
}
