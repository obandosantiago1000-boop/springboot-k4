package com.santyago.projectsanty.dto.request;
//se arma el cuerpo de la solicitud request

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
@Schema(description = "DATOS PARA CREAR PRODUCTO")
public record ProductoRequestDto(

        @Schema(description = "Nombre del producto",example = "Laptop Gamer")
        @NotBlank(message = "no debe estar vacio")
        @Size(min = 2,max = 50, message = "numero de campos invalido")
        String nombre,
        @Schema(description = "Marca del producto",example = "ASUS")
        @Size(min = 2,max = 50, message = "numero de campos invalido")
        @NotBlank(message = "no debe estar vacio")
        String marca,
        @Schema(description = "Precio de compra del producto",
                example = "1000000")
        @Max(value = 9999999, message = "no se aceptan mas de 7 digitos ")
        @NotNull(message = "no puede ser nulo")
        @Positive(message = "debe ser un valor positivo")
        BigDecimal precioCompra,
        @Schema(description = "Precio de venta del producto",
                example = "2000000")
        @NotNull(message = "no puede ser nulo")
        @Max(value = 9999999, message = "no se aceptan mas de 7 digitos ")
        @Positive(message = "debe ser un valor positivo")
        BigDecimal precioVenta,
        @Schema(description = "Stock del producto",
                example = "10")
        @Max(value = 99999, message = "no se aceptan mas de 5 digitos ")
        @NotNull(message = "stock no puede ser nulo")
        @PositiveOrZero(message = "solo positivo papi")
        Integer stock
) {

}
