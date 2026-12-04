package com.santyago.projectsanty.mapper;

import com.santyago.projectsanty.dto.request.ProductoRequestDto;
import com.santyago.projectsanty.dto.response.ProductoDetalleResponseDto;
import com.santyago.projectsanty.dto.response.ProductoResponseDto;
import com.santyago.projectsanty.model.Producto;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {
    public Producto dtoToEntity(ProductoRequestDto dto) {
        if (dto == null) return null;
        Producto p = new Producto();
        p.setNombre(dto.nombre());
        p.setMarca(dto.marca());
        p.setPrecioCompra(dto.precioCompra());
        p.setPrecioVenta(dto.precioVenta());
        p.setStock(dto.stock());
        return p;
    }

    public ProductoDetalleResponseDto entityToDtoDetalle(Producto producto){
        if (producto == null) return null;
        return new ProductoDetalleResponseDto(producto.getId(), producto.getNombre(),
                producto.getMarca(), producto.getPrecioVenta());
    }


    public ProductoResponseDto entityToDto(Producto producto) {
        if (producto == null) return null;
        return new ProductoResponseDto(producto.getId(),
                producto.getNombre(), producto.getMarca(),
                producto.getPrecioCompra(), producto.getPrecioVenta(),
                producto.getStock());
    }

    public void updateEntityFromDto(ProductoRequestDto dto, Producto p) {
        if (dto == null || p == null) return;
        p.setNombre(dto.nombre());
        p.setMarca(dto.marca());
        p.setPrecioCompra(dto.precioCompra());
        p.setPrecioVenta(dto.precioVenta());
        p.setStock(dto.stock());
    }
}
