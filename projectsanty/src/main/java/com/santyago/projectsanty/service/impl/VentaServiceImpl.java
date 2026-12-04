package com.santyago.projectsanty.service.impl;

import com.santyago.projectsanty.dto.request.VentaRequestDto;
import com.santyago.projectsanty.dto.response.VentaResponseDto;
import com.santyago.projectsanty.mapper.VentaMapper;
import com.santyago.projectsanty.model.Venta;
import com.santyago.projectsanty.repository.DetalleVentaRepository;
import com.santyago.projectsanty.repository.VentaRepository;
import com.santyago.projectsanty.service.VentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
@Service
@RequiredArgsConstructor
public class VentaServiceImpl implements VentaService {
    private final VentaRepository ventaRepository;
    private final VentaMapper ventaMapper;
    private  final DetalleVentaRepository detalleVentaRepository;

    @Override
    public VentaResponseDto guardar(VentaRequestDto dto) {
        return ventaMapper.entityToDto(
                ventaRepository.save(ventaMapper.dtoToEntity(dto)));
    }

    @Override
    public VentaResponseDto actualizar(VentaRequestDto dto, Long id) {
        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        ventaMapper.updateEntityFromDto(dto, venta);

        Venta ventaUpdate = ventaRepository.save(venta);

        return ventaMapper.entityToDto(ventaUpdate);
    }

    @Override
    public List<VentaResponseDto> listar() {
        return ventaRepository.findAll()
                .stream()
                .map(ventaMapper::entityToDto)
                .toList();
    }

    @Override
    public VentaResponseDto buscarId(Long id) {
        Venta v = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada!"));

        return ventaMapper.entityToDto(v);
    }

    @Override
    public void eliminar(Long id) {
        boolean foraneDetalle=detalleVentaRepository.existsByVenta_Id(id);
        if(foraneDetalle)throw new RuntimeException("la venta ya existe en un detalle");
        Venta v = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta a eliminar no encontrada!"));

        ventaRepository.delete(v);
    }

    @Override
    public List<VentaResponseDto> filtrarTotalMayorQue(BigDecimal valor) {
        return ventaRepository.findByTotalGreaterThan(valor)
                .stream()
                .map(ventaMapper::entityToDto)
                .toList();
    }

    @Override
    public List<VentaResponseDto> filtrarPorCliente(Long cliente) {
        return ventaRepository.findByCliente(cliente)
                .stream()
                .map(ventaMapper::entityToDto)
                .toList();
    }


}
