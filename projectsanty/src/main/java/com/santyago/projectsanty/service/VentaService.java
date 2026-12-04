package com.santyago.projectsanty.service;

import com.santyago.projectsanty.dto.request.VentaRequestDto;
import com.santyago.projectsanty.dto.response.VentaResponseDto;

import java.math.BigDecimal;
import java.util.List;

public interface VentaService {
    VentaResponseDto guardar(VentaRequestDto dto);
    VentaResponseDto actualizar(VentaRequestDto dto, Long id);
    List<VentaResponseDto> listar();
    VentaResponseDto buscarId (Long id);
    void eliminar(Long id);

    //las funciones que haran uso del repositoriy
    List<VentaResponseDto> filtrarTotalMayorQue(BigDecimal valor);
    List<VentaResponseDto> filtrarPorCliente(Long cliente);
}
