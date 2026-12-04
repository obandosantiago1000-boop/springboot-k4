package com.santyago.projectsanty.service;

import com.santyago.projectsanty.dto.request.DetalleVentaRequestDto;
import com.santyago.projectsanty.dto.response.DetalleVentaResponseDto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface DetalleVentaService  {
    DetalleVentaResponseDto guardar(DetalleVentaRequestDto dto);
    DetalleVentaResponseDto actualizar(DetalleVentaRequestDto dto, Long id);
    List<DetalleVentaResponseDto> listar();
    DetalleVentaResponseDto buscarId(Long id);
    void eliminar(Long id);

    // Las funciones que harán uso del repository
    List<DetalleVentaResponseDto> filtrarSubtotalMayorQue(BigDecimal valor);
    List<DetalleVentaResponseDto> filtrarPorVenta(Long venta);


}
