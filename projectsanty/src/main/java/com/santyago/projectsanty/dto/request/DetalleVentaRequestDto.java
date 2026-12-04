package com.santyago.projectsanty.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record DetalleVentaRequestDto(

        @Schema(description = "Cantidad de unidades del producto vendido",
                example = "2")
        @Max(value = 99999, message = "no se aceptan mas de 5 digitos")
        @NotNull(message = "stock no puede ser nulo")
        @PositiveOrZero(message = "solo positivo papi")
        Integer cantidad,

        @Schema(description = "Subtotal correspondiente a los productos vendidos",
                example = "2000000")
        @NotNull(message = "no puede ser nulo")
        @Positive(message = "debe ser un valor positivo")
        BigDecimal subtotal,

        @Schema(description = "ID del producto asociado al detalle de venta",
                example = "1")
        @NotNull(message = "no puede ser nulo")
        @Positive(message = "debe ser un valor positivo")
        Long productoId,

        @Schema(description = "ID de la venta asociada al detalle",
                example = "1")
        @NotNull(message = "no puede ser nulo")
        @Positive(message = "debe ser un valor positivo")
        Long ventaId

) {
}