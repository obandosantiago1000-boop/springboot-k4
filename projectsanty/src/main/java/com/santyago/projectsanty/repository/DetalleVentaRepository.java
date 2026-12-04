package com.santyago.projectsanty.repository;


import com.santyago.projectsanty.model.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
@Repository
public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {

    // ==========================================
    // 1. BUSQUEDAS POR CANTIDAD
    // ==========================================

    // Buscar por cantidad exacta
    List<DetalleVenta> findByCantidad(Integer cantidad);

    // Buscar cantidades mayores
    List<DetalleVenta> findByCantidadGreaterThan(Integer cantidad);

    // Buscar cantidades mayores o iguales
    List<DetalleVenta> findByCantidadGreaterThanEqual(Integer cantidad);

    // Buscar cantidades menores
    List<DetalleVenta> findByCantidadLessThan(Integer cantidad);

    // Buscar cantidades menores o iguales
    List<DetalleVenta> findByCantidadLessThanEqual(Integer cantidad);

    // Buscar cantidades dentro de un rango
    List<DetalleVenta> findByCantidadBetween(
            Integer minimo, Integer maximo);

    // Buscar cantidades diferentes
    List<DetalleVenta> findByCantidadNot(Integer cantidad);

    // Buscar determinadas cantidades
    List<DetalleVenta> findByCantidadIn(List<Integer> cantidades);

    // Excluir determinadas cantidades
    List<DetalleVenta> findByCantidadNotIn(List<Integer> cantidades);


    // ==========================================
    // 2. BUSQUEDAS POR SUBTOTAL
    // ==========================================

    // Buscar por subtotal exacto
    List<DetalleVenta> findBySubtotal(BigDecimal subtotal);

    // Buscar subtotales mayores
    List<DetalleVenta> findBySubtotalGreaterThan(BigDecimal subtotal);

    // Buscar subtotales mayores o iguales
    List<DetalleVenta> findBySubtotalGreaterThanEqual(BigDecimal subtotal);

    // Buscar subtotales menores
    List<DetalleVenta> findBySubtotalLessThan(BigDecimal subtotal);

    // Buscar subtotales menores o iguales
    List<DetalleVenta> findBySubtotalLessThanEqual(BigDecimal subtotal);

    // Buscar subtotales dentro de un rango
    List<DetalleVenta> findBySubtotalBetween(
            BigDecimal minimo, BigDecimal maximo);

    // Buscar subtotales diferentes
    List<DetalleVenta> findBySubtotalNot(BigDecimal subtotal);

    // Buscar determinados subtotales
    List<DetalleVenta> findBySubtotalIn(List<BigDecimal> subtotales);

    // Excluir determinados subtotales
    List<DetalleVenta> findBySubtotalNotIn(List<BigDecimal> subtotales);


    // ==========================================
    // 3. JPA - RELACION CON PRODUCTO
    // ==========================================

    // Buscar detalles mediante el ID del producto
    List<DetalleVenta> findByProducto_Id(Long productoId);

    // Buscar detalles de productos diferentes
    List<DetalleVenta> findByProducto_IdNot(Long productoId);

    // Buscar detalles de varios productos
    List<DetalleVenta> findByProducto_IdIn(List<Long> productosIds);

    // Excluir determinados productos
    List<DetalleVenta> findByProducto_IdNotIn(List<Long> productosIds);

    // Buscar mediante el nombre exacto del producto
    List<DetalleVenta> findByProducto_Nombre(String nombre);

    // Buscar nombre ignorando mayusculas y minusculas
    List<DetalleVenta> findByProducto_NombreIgnoreCase(String nombre);

    // Buscar productos cuyo nombre contenga un texto
    List<DetalleVenta> findByProducto_NombreContainingIgnoreCase(
            String nombre);

    // Buscar productos cuyo nombre comience con un texto
    List<DetalleVenta> findByProducto_NombreStartingWithIgnoreCase(
            String nombre);

    // Buscar productos cuyo nombre termine con un texto
    List<DetalleVenta> findByProducto_NombreEndingWithIgnoreCase(
            String nombre);

    // Buscar detalles mediante la marca del producto
    List<DetalleVenta> findByProducto_MarcaIgnoreCase(String marca);

    // Buscar marcas que contengan un texto
    List<DetalleVenta> findByProducto_MarcaContainingIgnoreCase(
            String marca);

    // Buscar detalles de varias marcas
    List<DetalleVenta> findByProducto_MarcaIn(List<String> marcas);

    // Buscar por precio de compra actual del producto
    List<DetalleVenta> findByProducto_PrecioCompraGreaterThan(
            BigDecimal precio);

    // Buscar por precio de venta actual del producto
    List<DetalleVenta> findByProducto_PrecioVentaGreaterThan(
            BigDecimal precio);

    // Buscar por rango de precios actuales de venta
    List<DetalleVenta> findByProducto_PrecioVentaBetween(
            BigDecimal minimo, BigDecimal maximo);

    // Buscar detalles de productos con stock actual bajo
    List<DetalleVenta> findByProducto_StockLessThanEqual(
            Integer stock);

    // Buscar detalles de productos disponibles actualmente
    List<DetalleVenta> findByProducto_StockGreaterThan(
            Integer stock);


    // ==========================================
    // 4. JPA - RELACION CON VENTA
    // ==========================================

    // Buscar todos los detalles de una venta
    List<DetalleVenta> findByVenta_Id(Long ventaId);

    // Buscar detalles de ventas diferentes
    List<DetalleVenta> findByVenta_IdNot(Long ventaId);

    // Buscar detalles de varias ventas
    List<DetalleVenta> findByVenta_IdIn(List<Long> ventasIds);

    // Excluir determinadas ventas
    List<DetalleVenta> findByVenta_IdNotIn(List<Long> ventasIds);

    // Buscar detalles mediante el cliente de la venta
    List<DetalleVenta> findByVenta_Cliente(Long cliente);

    // Buscar detalles de varios clientes
    List<DetalleVenta> findByVenta_ClienteIn(List<Long> clientes);

    // Buscar detalles segun el total de la venta
    List<DetalleVenta> findByVenta_Total(BigDecimal total);

    // Buscar detalles de ventas con total superior
    List<DetalleVenta> findByVenta_TotalGreaterThan(BigDecimal total);

    // Buscar detalles de ventas con total inferior
    List<DetalleVenta> findByVenta_TotalLessThan(BigDecimal total);

    // Buscar detalles de ventas dentro de un rango
    List<DetalleVenta> findByVenta_TotalBetween(
            BigDecimal minimo, BigDecimal maximo);

    // Buscar detalles de ventas con determinados vueltos
    List<DetalleVenta> findByVenta_Vueltos(BigDecimal vueltos);

    // Buscar detalles de ventas con vueltos superiores
    List<DetalleVenta> findByVenta_VueltosGreaterThan(
            BigDecimal vueltos);


    // ==========================================
    // 5. OPERADORES LOGICOS Y FILTROS COMBINADOS
    // ==========================================

    // Buscar por producto y venta
    List<DetalleVenta> findByProducto_IdAndVenta_Id(
            Long productoId, Long ventaId);

    // Buscar por producto o venta
    List<DetalleVenta> findByProducto_IdOrVenta_Id(
            Long productoId, Long ventaId);

    // Buscar detalles de un producto y un cliente
    List<DetalleVenta> findByProducto_IdAndVenta_Cliente(
            Long productoId, Long cliente);

    // Buscar por cantidad y subtotal
    List<DetalleVenta> findByCantidadAndSubtotal(
            Integer cantidad, BigDecimal subtotal);

    // Buscar por cantidad minima y subtotal minimo
    List<DetalleVenta> findByCantidadGreaterThanAndSubtotalGreaterThan(
            Integer cantidad, BigDecimal subtotal);

    // Buscar detalles de un producto con cantidad superior
    List<DetalleVenta> findByProducto_IdAndCantidadGreaterThan(
            Long productoId, Integer cantidad);

    // Buscar detalles de una venta con subtotal superior
    List<DetalleVenta> findByVenta_IdAndSubtotalGreaterThan(
            Long ventaId, BigDecimal subtotal);

    // Buscar detalles de una marca y un cliente
    List<DetalleVenta> findByProducto_MarcaIgnoreCaseAndVenta_Cliente(
            String marca, Long cliente);

    // Buscar detalles por nombre y marca del producto
    List<DetalleVenta> findByProducto_NombreContainingIgnoreCaseAndProducto_MarcaIgnoreCase(
            String nombre, String marca);

    // Buscar por producto y rango de subtotales
    List<DetalleVenta> findByProducto_IdAndSubtotalBetween(
            Long productoId, BigDecimal minimo, BigDecimal maximo);

    // Buscar por venta y cantidad minima
    List<DetalleVenta> findByVenta_IdAndCantidadGreaterThanEqual(
            Long ventaId, Integer cantidad);

    // Buscar por cliente y subtotal minimo
    List<DetalleVenta> findByVenta_ClienteAndSubtotalGreaterThanEqual(
            Long cliente, BigDecimal subtotal);

    // Buscar por marca y rango de cantidades
    List<DetalleVenta> findByProducto_MarcaIgnoreCaseAndCantidadBetween(
            String marca, Integer minimo, Integer maximo);

    // Buscar mediante una lista de IDs
    List<DetalleVenta> findByIdIn(List<Long> ids);

    // Excluir mediante una lista de IDs
    List<DetalleVenta> findByIdNotIn(List<Long> ids);


    // ==========================================
    // 6. VERIFICAR EXISTENCIA
    // ==========================================

    // Verificar si un producto ha sido vendido
    boolean existsByProducto_Id(Long productoId);

    // Verificar si una venta contiene detalles
    boolean existsByVenta_Id(Long ventaId);

    // Verificar si un cliente tiene detalles de compra
    boolean existsByVenta_Cliente(Long cliente);

    // Verificar si una venta contiene determinado producto
    boolean existsByVenta_IdAndProducto_Id(
            Long ventaId, Long productoId);

    // Verificar si un cliente ha comprado determinado producto
    boolean existsByVenta_ClienteAndProducto_Id(
            Long cliente, Long productoId);

    // Verificar si existen cantidades superiores
    boolean existsByCantidadGreaterThan(Integer cantidad);

    // Verificar si existen subtotales superiores
    boolean existsBySubtotalGreaterThan(BigDecimal subtotal);

    // Verificar si se han vendido productos de una marca
    boolean existsByProducto_MarcaIgnoreCase(String marca);

    // Verificar si existe un detalle diferente para el mismo producto y venta
    boolean existsByVenta_IdAndProducto_IdAndIdNot(
            Long ventaId, Long productoId, Long id);


    // ==========================================
    // 7. CONTAR DETALLES
    // ==========================================

    // Contar detalles asociados a un producto
    long countByProducto_Id(Long productoId);

    // Contar detalles de una venta
    long countByVenta_Id(Long ventaId);

    // Contar detalles de un cliente
    long countByVenta_Cliente(Long cliente);

    // Contar detalles de una marca
    long countByProducto_MarcaIgnoreCase(String marca);

    // Contar detalles con determinada cantidad
    long countByCantidad(Integer cantidad);

    // Contar detalles con cantidad superior
    long countByCantidadGreaterThan(Integer cantidad);

    // Contar detalles dentro de un rango de cantidades
    long countByCantidadBetween(Integer minimo, Integer maximo);

    // Contar detalles con subtotal superior
    long countBySubtotalGreaterThan(BigDecimal subtotal);

    // Contar detalles dentro de un rango de subtotales
    long countBySubtotalBetween(
            BigDecimal minimo, BigDecimal maximo);

    // Contar detalles de un producto dentro de una venta
    long countByProducto_IdAndVenta_Id(
            Long productoId, Long ventaId);

    // Contar detalles de un producto comprado por un cliente
    long countByProducto_IdAndVenta_Cliente(
            Long productoId, Long cliente);


    // ==========================================
    // 8. ORDENAMIENTO
    // ==========================================

    // Ordenar por ID ascendente
    List<DetalleVenta> findAllByOrderByIdAsc();

    // Ordenar por ID descendente
    List<DetalleVenta> findAllByOrderByIdDesc();

    // Ordenar de menor a mayor cantidad
    List<DetalleVenta> findAllByOrderByCantidadAsc();

    // Ordenar de mayor a menor cantidad
    List<DetalleVenta> findAllByOrderByCantidadDesc();

    // Ordenar de menor a mayor subtotal
    List<DetalleVenta> findAllByOrderBySubtotalAsc();

    // Ordenar de mayor a menor subtotal
    List<DetalleVenta> findAllByOrderBySubtotalDesc();

    // Ordenar alfabeticamente por nombre del producto
    List<DetalleVenta> findAllByOrderByProducto_NombreAsc();

    // Ordenar alfabeticamente por marca del producto
    List<DetalleVenta> findAllByOrderByProducto_MarcaAsc();

    // Ordenar mediante el ID de la venta
    List<DetalleVenta> findAllByOrderByVenta_IdDesc();

    // Ordenar detalles de una venta por subtotal
    List<DetalleVenta> findByVenta_IdOrderBySubtotalDesc(
            Long ventaId);

    // Ordenar detalles de un producto por cantidad
    List<DetalleVenta> findByProducto_IdOrderByCantidadDesc(
            Long productoId);

    // Ordenar detalles de un cliente por subtotal
    List<DetalleVenta> findByVenta_ClienteOrderBySubtotalDesc(
            Long cliente);

    // Ordenar por cantidad y posteriormente por subtotal
    List<DetalleVenta> findAllByOrderByCantidadDescSubtotalDesc();


    // ==========================================
    // 9. LIMITAR RESULTADOS (TOP / FIRST)
    // ==========================================

    // Obtener el detalle con mayor cantidad
    Optional<DetalleVenta> findFirstByOrderByCantidadDesc();

    // Obtener el detalle con menor cantidad
    Optional<DetalleVenta> findFirstByOrderByCantidadAsc();

    // Obtener el detalle con mayor subtotal
    Optional<DetalleVenta> findFirstByOrderBySubtotalDesc();

    // Obtener el detalle con menor subtotal
    Optional<DetalleVenta> findFirstByOrderBySubtotalAsc();

    // Obtener el detalle con el ID mas alto
    Optional<DetalleVenta> findFirstByOrderByIdDesc();

    // Obtener los 5 detalles con mayor cantidad
    List<DetalleVenta> findTop5ByOrderByCantidadDesc();

    // Obtener los 5 detalles con mayor subtotal
    List<DetalleVenta> findTop5ByOrderBySubtotalDesc();

    // Obtener los 5 detalles con menor subtotal
    List<DetalleVenta> findTop5ByOrderBySubtotalAsc();

    // Obtener los 10 detalles con ID mas alto
    List<DetalleVenta> findTop10ByOrderByIdDesc();

    // Obtener los 5 detalles de mayor cantidad de un producto
    List<DetalleVenta> findTop5ByProducto_IdOrderByCantidadDesc(
            Long productoId);

    // Obtener los 5 detalles de mayor subtotal de un cliente
    List<DetalleVenta> findTop5ByVenta_ClienteOrderBySubtotalDesc(
            Long cliente);

    // Obtener el detalle de mayor subtotal de una venta
    Optional<DetalleVenta> findFirstByVenta_IdOrderBySubtotalDesc(
            Long ventaId);


    // ==========================================
    // 10. PAGINACION
    // ==========================================

    // Obtener detalles de un producto mediante paginas
    Page<DetalleVenta> findByProducto_Id(
            Long productoId, Pageable pageable);

    // Obtener detalles de una venta mediante paginas
    Page<DetalleVenta> findByVenta_Id(
            Long ventaId, Pageable pageable);

    // Obtener detalles de un cliente mediante paginas
    Page<DetalleVenta> findByVenta_Cliente(
            Long cliente, Pageable pageable);

    // Obtener detalles por nombre del producto mediante paginas
    Page<DetalleVenta> findByProducto_NombreContainingIgnoreCase(
            String nombre, Pageable pageable);

    // Obtener detalles de una marca mediante paginas
    Page<DetalleVenta> findByProducto_MarcaIgnoreCase(
            String marca, Pageable pageable);

    // Obtener detalles por rango de subtotales mediante paginas
    Page<DetalleVenta> findBySubtotalBetween(
            BigDecimal minimo,
            BigDecimal maximo,
            Pageable pageable);


    // ==========================================
    // 11. JPQL - CONSULTAS GENERALES
    // ==========================================

    // Buscar detalles con cantidades positivas
    @Query("""
            SELECT d FROM DetalleVenta d
            WHERE d.cantidad > 0
            """)
    List<DetalleVenta> buscarDetallesConCantidadPositiva();

    // Buscar detalles con subtotales positivos
    @Query("""
            SELECT d FROM DetalleVenta d
            WHERE d.subtotal > 0
            """)
    List<DetalleVenta> buscarDetallesConSubtotalPositivo();

    // Buscar detalles con cantidades invalidas o subtotales negativos
    @Query("""
            SELECT d FROM DetalleVenta d
            WHERE d.cantidad <= 0 OR d.subtotal < 0
            """)
    List<DetalleVenta> buscarDetallesInvalidos();

    // Obtener los IDs de productos vendidos sin repetir
    @Query("""
            SELECT DISTINCT d.producto.id
            FROM DetalleVenta d
            ORDER BY d.producto.id ASC
            """)
    List<Long> obtenerIdsProductosVendidos();

    // Obtener los IDs de ventas sin repetir
    @Query("""
            SELECT DISTINCT d.venta.id
            FROM DetalleVenta d
            ORDER BY d.venta.id ASC
            """)
    List<Long> obtenerIdsVentas();

    // Obtener las marcas de productos vendidos sin repetir
    @Query("""
            SELECT DISTINCT d.producto.marca
            FROM DetalleVenta d
            ORDER BY d.producto.marca ASC
            """)
    List<String> obtenerMarcasVendidas();

    // Obtener los clientes que tienen detalles de compra
    @Query("""
            SELECT DISTINCT d.venta.cliente
            FROM DetalleVenta d
            ORDER BY d.venta.cliente ASC
            """)
    List<Long> obtenerClientesConCompras();


    // ==========================================
    // 12. JPQL - JOIN ENTRE ENTIDADES
    // ==========================================

    // Consultar detalles mediante JOIN con Producto
    @Query("""
            SELECT d FROM DetalleVenta d
            JOIN d.producto p
            WHERE p.id = :productoId
            """)
    List<DetalleVenta> buscarDetallesPorProducto(
            @Param("productoId") Long productoId);

    // Consultar detalles mediante JOIN con Venta
    @Query("""
            SELECT d FROM DetalleVenta d
            JOIN d.venta v
            WHERE v.id = :ventaId
            """)
    List<DetalleVenta> buscarDetallesPorVenta(
            @Param("ventaId") Long ventaId);

    // Consultar detalles mediante JOIN con Producto y Venta
    @Query("""
            SELECT d FROM DetalleVenta d
            JOIN d.producto p
            JOIN d.venta v
            WHERE p.id = :productoId
            AND v.cliente = :cliente
            """)
    List<DetalleVenta> buscarProductoCompradoPorCliente(
            @Param("productoId") Long productoId,
            @Param("cliente") Long cliente);

    // Buscar detalles por marca y total de la venta
    @Query("""
            SELECT d FROM DetalleVenta d
            JOIN d.producto p
            JOIN d.venta v
            WHERE LOWER(p.marca) = LOWER(:marca)
            AND v.total >= :total
            """)
    List<DetalleVenta> buscarDetallesPorMarcaYTotal(
            @Param("marca") String marca,
            @Param("total") BigDecimal total);

    // Buscar detalles de productos agotados actualmente
    @Query("""
            SELECT d FROM DetalleVenta d
            JOIN d.producto p
            WHERE p.stock = 0
            """)
    List<DetalleVenta> buscarDetallesDeProductosAgotados();

    // Obtener informacion especifica de las tres entidades
    @Query("""
            SELECT d.id,
                   p.id,
                   p.nombre,
                   p.marca,
                   d.cantidad,
                   d.subtotal,
                   v.id,
                   v.cliente
            FROM DetalleVenta d
            JOIN d.producto p
            JOIN d.venta v
            """)
    List<Object[]> obtenerInformacionCompleta();


    // ==========================================
    // 13. JPQL - JOIN FETCH
    // Cargar relaciones LAZY en la misma consulta
    // ==========================================

    // Obtener detalles incluyendo sus productos
    @Query("""
            SELECT d FROM DetalleVenta d
            JOIN FETCH d.producto
            """)
    List<DetalleVenta> obtenerDetallesConProductos();

    // Obtener detalles incluyendo sus ventas
    @Query("""
            SELECT d FROM DetalleVenta d
            JOIN FETCH d.venta
            """)
    List<DetalleVenta> obtenerDetallesConVentas();

    // Obtener detalles con productos y ventas
    @Query("""
            SELECT d FROM DetalleVenta d
            JOIN FETCH d.producto
            JOIN FETCH d.venta
            """)
    List<DetalleVenta> obtenerDetallesCompletos();

    // Buscar un detalle por ID cargando ambas relaciones
    @Query("""
            SELECT d FROM DetalleVenta d
            JOIN FETCH d.producto
            JOIN FETCH d.venta
            WHERE d.id = :id
            """)
    Optional<DetalleVenta> buscarDetalleCompletoPorId(
            @Param("id") Long id);

    // Obtener todos los detalles completos de una venta
    @Query("""
            SELECT d FROM DetalleVenta d
            JOIN FETCH d.producto
            JOIN FETCH d.venta
            WHERE d.venta.id = :ventaId
            """)
    List<DetalleVenta> obtenerDetallesCompletosPorVenta(
            @Param("ventaId") Long ventaId);

    // Obtener los detalles completos de un cliente
    @Query("""
            SELECT d FROM DetalleVenta d
            JOIN FETCH d.producto
            JOIN FETCH d.venta
            WHERE d.venta.cliente = :cliente
            """)
    List<DetalleVenta> obtenerDetallesCompletosPorCliente(
            @Param("cliente") Long cliente);

    // Obtener detalles completos mediante paginacion
    @Query(
            value = """
                    SELECT d FROM DetalleVenta d
                    JOIN FETCH d.producto
                    JOIN FETCH d.venta
                    """,
            countQuery = """
                    SELECT COUNT(d) FROM DetalleVenta d
                    """
    )
    Page<DetalleVenta> obtenerDetallesCompletosPaginados(
            Pageable pageable);


    // ==========================================
    // 14. JPQL - CALCULAR CANTIDADES VENDIDAS
    // ==========================================

    // Calcular todas las unidades vendidas
    @Query("""
            SELECT COALESCE(SUM(d.cantidad), 0)
            FROM DetalleVenta d
            """)
    Long calcularCantidadTotalVendida();

    // Calcular las unidades vendidas de un producto
    @Query("""
            SELECT COALESCE(SUM(d.cantidad), 0)
            FROM DetalleVenta d
            WHERE d.producto.id = :productoId
            """)
    Long calcularCantidadVendidaPorProducto(
            @Param("productoId") Long productoId);

    // Calcular las unidades vendidas en una venta
    @Query("""
            SELECT COALESCE(SUM(d.cantidad), 0)
            FROM DetalleVenta d
            WHERE d.venta.id = :ventaId
            """)
    Long calcularCantidadVendidaPorVenta(
            @Param("ventaId") Long ventaId);

    // Calcular las unidades compradas por un cliente
    @Query("""
            SELECT COALESCE(SUM(d.cantidad), 0)
            FROM DetalleVenta d
            WHERE d.venta.cliente = :cliente
            """)
    Long calcularCantidadCompradaPorCliente(
            @Param("cliente") Long cliente);

    // Calcular las unidades vendidas de una marca
    @Query("""
            SELECT COALESCE(SUM(d.cantidad), 0)
            FROM DetalleVenta d
            WHERE LOWER(d.producto.marca) = LOWER(:marca)
            """)
    Long calcularCantidadVendidaPorMarca(
            @Param("marca") String marca);

    // Calcular cuanto ha comprado un cliente de un producto
    @Query("""
            SELECT COALESCE(SUM(d.cantidad), 0)
            FROM DetalleVenta d
            WHERE d.producto.id = :productoId
            AND d.venta.cliente = :cliente
            """)
    Long calcularCantidadCompradaDeProducto(
            @Param("productoId") Long productoId,
            @Param("cliente") Long cliente);


    // ==========================================
    // 15. JPQL - CALCULOS ECONOMICOS
    // ==========================================

    // Calcular la suma de todos los subtotales
    @Query("""
            SELECT COALESCE(SUM(d.subtotal), 0)
            FROM DetalleVenta d
            """)
    BigDecimal calcularIngresosTotales();

    // Calcular el valor acumulado de un producto vendido
    @Query("""
            SELECT COALESCE(SUM(d.subtotal), 0)
            FROM DetalleVenta d
            WHERE d.producto.id = :productoId
            """)
    BigDecimal calcularIngresosPorProducto(
            @Param("productoId") Long productoId);

    // Calcular la suma de subtotales de una venta
    @Query("""
            SELECT COALESCE(SUM(d.subtotal), 0)
            FROM DetalleVenta d
            WHERE d.venta.id = :ventaId
            """)
    BigDecimal calcularTotalPorVenta(
            @Param("ventaId") Long ventaId);

    // Calcular el valor de los detalles comprados por un cliente
    @Query("""
            SELECT COALESCE(SUM(d.subtotal), 0)
            FROM DetalleVenta d
            WHERE d.venta.cliente = :cliente
            """)
    BigDecimal calcularTotalCompradoPorCliente(
            @Param("cliente") Long cliente);

    // Calcular los ingresos generados por una marca
    @Query("""
            SELECT COALESCE(SUM(d.subtotal), 0)
            FROM DetalleVenta d
            WHERE LOWER(d.producto.marca) = LOWER(:marca)
            """)
    BigDecimal calcularIngresosPorMarca(
            @Param("marca") String marca);

    // Calcular el gasto de un cliente en determinado producto
    @Query("""
            SELECT COALESCE(SUM(d.subtotal), 0)
            FROM DetalleVenta d
            WHERE d.producto.id = :productoId
            AND d.venta.cliente = :cliente
            """)
    BigDecimal calcularGastoClientePorProducto(
            @Param("productoId") Long productoId,
            @Param("cliente") Long cliente);

    // Calcular el precio unitario efectivo de un detalle
    @Query("""
            SELECT d.subtotal / d.cantidad
            FROM DetalleVenta d
            WHERE d.id = :id
            AND d.cantidad > 0
            """)
    Optional<BigDecimal> calcularPrecioUnitario(
            @Param("id") Long id);

    List<DetalleVenta> id(Long id);
}
