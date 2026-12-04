package com.santyago.projectsanty.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

public record ActualizarNombreProductoRequestDto(

        @Schema(description = "Nuevo nombre del producto",
                example = "Laptop ASUS Gamer")
        @NotNull(message = "no debe ser nulo")
        @NotBlank(message = "no debe estar vacio")
        @Size(min = 2, max = 50, message = "numero de campos invalido")
        String nombre

) {
}