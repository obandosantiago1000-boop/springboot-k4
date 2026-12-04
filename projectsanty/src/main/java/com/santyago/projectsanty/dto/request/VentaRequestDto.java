package com.santyago.projectsanty.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record VentaRequestDto(

        @Schema(description = "Valor total de la venta",
                example = "2000000")
        @NotNull(message = "no puede ser nulo")
        @Positive(message = "debe ser un valor positivo")
        BigDecimal total,

        @Schema(description = "ID del cliente asociado a la venta",
                example = "1")
        @NotNull(message = "no puede ser nulo")
        @Positive(message = "debe ser un valor positivo")
        Long cliente,

        @Schema(description = "Valor de los vueltos entregados al cliente",
                example = "50000")
        @Positive(message = "debe ser un valor positivo")
        @NotNull(message = "no puede ser nulo")
        BigDecimal vueltos

) {
}