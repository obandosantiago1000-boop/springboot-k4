package com.santyago.projectsanty.mapper;

import com.santyago.projectsanty.dto.request.DetalleVentaRequestDto;
import com.santyago.projectsanty.dto.response.DetalleVentaResponseDto;
import com.santyago.projectsanty.dto.response.ProductoDetalleResponseDto;
import com.santyago.projectsanty.dto.response.VentaResponseDto;
import com.santyago.projectsanty.model.DetalleVenta;
import com.santyago.projectsanty.model.Producto;
import com.santyago.projectsanty.model.Venta;
import org.springframework.stereotype.Component;

@Component
public class DetalleVentaMapper {
    public DetalleVentaResponseDto entityTODto(DetalleVenta detalleVenta,
                                               ProductoDetalleResponseDto productoDetalleResponseDto,
                                               VentaResponseDto ventaResponseDto){
        return new DetalleVentaResponseDto(detalleVenta.getId(),detalleVenta.getCantidad(),
                detalleVenta.getSubtotal(),productoDetalleResponseDto,ventaResponseDto);
    }
    public void updateEntityToDto(DetalleVenta detalleVenta, DetalleVentaRequestDto dto, Producto producto,
                                  Venta venta){
        detalleVenta.setCantidad(dto.cantidad());
        detalleVenta.setProducto(producto);
        detalleVenta.setVenta(venta);
        detalleVenta.setSubtotal(dto.subtotal());
    }

    public DetalleVenta DtoToEntity(DetalleVentaRequestDto dto, Producto producto,
                                    Venta venta){
        DetalleVenta detalleVenta=new DetalleVenta();
        detalleVenta.setCantidad(dto.cantidad());
        detalleVenta.setProducto(producto);
        detalleVenta.setVenta(venta);
        detalleVenta.setSubtotal(dto.subtotal());
        return detalleVenta;
    }
}
