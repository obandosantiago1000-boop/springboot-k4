package com.santyago.projectsanty.service.impl;


    import com.santyago.projectsanty.dto.request.DetalleVentaRequestDto;
    import com.santyago.projectsanty.dto.response.DetalleVentaResponseDto;
    import com.santyago.projectsanty.dto.response.ProductoDetalleResponseDto;
    import com.santyago.projectsanty.dto.response.VentaResponseDto;
    import com.santyago.projectsanty.mapper.DetalleVentaMapper;
    import com.santyago.projectsanty.mapper.ProductoMapper;
    import com.santyago.projectsanty.mapper.VentaMapper;
    import com.santyago.projectsanty.model.DetalleVenta;
    import com.santyago.projectsanty.model.Producto;
    import com.santyago.projectsanty.model.Venta;
    import com.santyago.projectsanty.repository.DetalleVentaRepository;
    import com.santyago.projectsanty.repository.ProductoRepository;
    import com.santyago.projectsanty.repository.VentaRepository;
    import com.santyago.projectsanty.service.DetalleVentaService;
    import lombok.RequiredArgsConstructor;
    import org.springframework.stereotype.Service;

    import java.math.BigDecimal;
    import java.util.List;


@Service
    @RequiredArgsConstructor
    public class DetalleVentaServiceImpl implements DetalleVentaService {
        private final DetalleVentaRepository detalleVentaRepository;
        private final DetalleVentaMapper detalleVentaMapper;
        private final VentaRepository ventaRepository;
        private final ProductoRepository productoRepository;
        private final ProductoMapper productoMapper;
        private final VentaMapper ventaMapper;

        @Override
        public DetalleVentaResponseDto guardar(DetalleVentaRequestDto dto) {

            Producto producto = productoRepository.findById(dto.productoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            Venta venta = ventaRepository.findById(dto.ventaId())
                    .orElseThrow(() -> new RuntimeException("Venta no encontrado"));

            DetalleVenta detalleVenta = detalleVentaMapper.DtoToEntity(dto, producto, venta);

            //Una vez creada la entidad pasamos a insertar con JPA e Hibernate.
            DetalleVenta detalleVentaInsertado = detalleVentaRepository.save(detalleVenta);

            //Vamos a armar los subjson.
            ProductoDetalleResponseDto dtoProducto = productoMapper.entityToDtoDetalle(detalleVentaInsertado.getProducto());

            VentaResponseDto dtoVenta = ventaMapper.entityToDto(detalleVentaInsertado.getVenta());

            //Se transforma todo en el json de respuesta
            return detalleVentaMapper.entityTODto(detalleVentaRepository.save(detalleVenta), dtoProducto, dtoVenta);
        }

    @Override
    public DetalleVentaResponseDto actualizar(DetalleVentaRequestDto dto, Long id) {
        DetalleVenta detalleVentaDB=detalleVentaRepository.findById(id)
          .orElseThrow(()->new RuntimeException("detalle de venta inexistente"));
        Producto productoNew=productoRepository.findById(dto.productoId())
                .orElseThrow(()->new RuntimeException("producto no existe"));
        Venta ventaNew=ventaRepository.findById(dto.ventaId())
                .orElseThrow(()->new RuntimeException("venta no existe"));
        DetalleVenta detalleVentaActualizado=detalleVentaRepository.save(detalleVentaDB);

        detalleVentaMapper.updateEntityToDto(detalleVentaDB,dto,productoNew,ventaNew);
        return detalleVentaMapper.entityTODto(detalleVentaDB,
                productoMapper.entityToDtoDetalle(productoNew),ventaMapper.entityToDto((ventaNew)));

    }

    @Override
    public List<DetalleVentaResponseDto> listar() {
            return detalleVentaRepository.findAll().stream().map(
                    dv-> detalleVentaMapper.entityTODto(dv,
                            productoMapper.entityToDtoDetalle(dv.getProducto()),
                            ventaMapper.entityToDto(dv.getVenta()))).toList();

    }

    @Override
    public DetalleVentaResponseDto buscarId(Long id) {
        DetalleVenta detalleVentaDB=detalleVentaRepository.findById(id)
                .orElseThrow(()->new RuntimeException("detalle de venta inexistente"));

        return  detalleVentaMapper.entityTODto(detalleVentaDB,productoMapper.entityToDtoDetalle(detalleVentaDB.getProducto()),
                ventaMapper.entityToDto(detalleVentaDB.getVenta()));
    }

    @Override
    public void eliminar(Long id) {
        DetalleVenta detalleVentaDB=detalleVentaRepository.findById(id)
                .orElseThrow(()->new RuntimeException("detalle de venta inexistente"));
        detalleVentaRepository.delete(detalleVentaDB);

    }

    @Override
    public List<DetalleVentaResponseDto> filtrarSubtotalMayorQue(BigDecimal valor) {
        return detalleVentaRepository.findBySubtotalGreaterThan(valor)
                .stream()
                .map(detalleVenta -> detalleVentaMapper.entityTODto(
                        detalleVenta,
                        productoMapper.entityToDtoDetalle(detalleVenta.getProducto()),
                        ventaMapper.entityToDto(detalleVenta.getVenta())
                ))
                .toList();
    }

    @Override
    public List<DetalleVentaResponseDto> filtrarPorVenta(Long venta) {
        return detalleVentaRepository.findByVenta_Id(venta)
                .stream()
                .map(detalleVenta -> detalleVentaMapper.entityTODto(
                        detalleVenta,
                        productoMapper.entityToDtoDetalle(detalleVenta.getProducto()),
                        ventaMapper.entityToDto(detalleVenta.getVenta())
                ))
                .toList();
    }


}

