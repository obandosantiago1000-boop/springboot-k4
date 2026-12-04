package com.santyago.projectsanty.service.impl;

import com.santyago.projectsanty.dto.request.ProductoRequestDto;
import com.santyago.projectsanty.dto.response.ProductoResponseDto;
import com.santyago.projectsanty.mapper.ProductoMapper;
import com.santyago.projectsanty.model.Producto;
import com.santyago.projectsanty.repository.DetalleVentaRepository;
import com.santyago.projectsanty.repository.ProductoRepository;
import com.santyago.projectsanty.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {


    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;
    private final DetalleVentaRepository detalleVentaRepository;

    @Override
    public ProductoResponseDto actualizarNombre(Long id, String nuevoNombre) {
        Producto producto=productoRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            producto.setNombre(nuevoNombre);
        return productoMapper.entityToDto(productoRepository.save(producto));
    }

    @Override
    public ProductoResponseDto guardar(ProductoRequestDto dto) {
    /*Producto producto = productoMapper.dtoToEntity(dto);
    Producto productoIngresado = productoRepository.save(producto);
    return productoMapper.entityToDto(productoIngresado);*/
        return productoMapper.entityToDto(productoRepository.save(productoMapper.dtoToEntity(dto)));
    }

    @Override
    public ProductoResponseDto actualizar(ProductoRequestDto dto, Long id) {
        Producto producto = productoRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        productoMapper.updateEntityFromDto(dto, producto);
        Producto productoUpdate = productoRepository.save(producto);
        return productoMapper.entityToDto(productoUpdate);
    }

    @Override
    public List<ProductoResponseDto> listar() {
        return productoRepository.findAll().stream().map(productoMapper::entityToDto).toList();
    }

    @Override
    public ProductoResponseDto buscarId(Long id) {
        Producto p = productoRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado!"));
        return productoMapper.entityToDto(p);
    }

    @Override
    public void eliminar(Long id) {
        boolean foraneDetalle=detalleVentaRepository.existsByProducto_Id(id);
        if(foraneDetalle)throw new RuntimeException("el producto ya existe en un detalle");

        Producto p = productoRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto a eliminar no encontrado!"));
        productoRepository.delete(p);
    }

    @Override
    public List<ProductoResponseDto> filtrarprecioCompraMayorQue(BigDecimal valor) {
        return productoRepository.findByPrecioCompraGreaterThan(valor).stream().map(productoMapper::entityToDto).toList();
    }

    @Override
    public List<ProductoResponseDto> filtrarPorNombre(String nombre) {
        return productoRepository.findByNombre(nombre).stream().map(productoMapper::entityToDto).toList();
    }
}
