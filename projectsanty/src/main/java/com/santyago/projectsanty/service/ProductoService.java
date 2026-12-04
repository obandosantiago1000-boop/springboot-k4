package com.santyago.projectsanty.service;

import com.santyago.projectsanty.dto.request.ProductoRequestDto;
import com.santyago.projectsanty.dto.response.ProductoResponseDto;

import java.math.BigDecimal;
import java.util.List;

public interface ProductoService {
    ProductoResponseDto guardar(ProductoRequestDto dto);
    ProductoResponseDto actualizar(ProductoRequestDto dto, Long id);
    List<ProductoResponseDto> listar();
    ProductoResponseDto buscarId (Long id);
    void eliminar(Long id);
    ProductoResponseDto actualizarNombre(Long id,String nuevoNombre);

    //las funciones que haran uso del repositoriy
    List<ProductoResponseDto> filtrarprecioCompraMayorQue(BigDecimal valor);
    List<ProductoResponseDto> filtrarPorNombre(String nombre);
}
