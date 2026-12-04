package com.santyago.projectsanty.dto.response;

import java.math.BigDecimal;

public record DetalleVentaResponseDto(
        Long id,
        Integer cantidad,
        BigDecimal subtotal,
        ProductoDetalleResponseDto producto,
        VentaResponseDto venta
) {
}
