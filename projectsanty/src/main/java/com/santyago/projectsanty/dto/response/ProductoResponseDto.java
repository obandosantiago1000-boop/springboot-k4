package com.santyago.projectsanty.dto.response;

import java.math.BigDecimal;

public record ProductoResponseDto(
        Long id, String nombre, String marca, BigDecimal precioCompra, BigDecimal precioVenta,Integer stock
) {
}
