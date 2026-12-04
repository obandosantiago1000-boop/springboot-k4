package com.santyago.projectsanty.repository;

import com.santyago.projectsanty.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
@Repository

public interface ProductoRepository extends JpaRepository<Producto,Long> {


        // ==========================================
        // 1. BUSQUEDAS POR NOMBRE
        // ==========================================

        // Buscar por nombre exacto
        List<Producto> findByNombre(String nombre);

        // Buscar ignorando mayusculas y minusculas
        List<Producto> findByNombreIgnoreCase(String nombre);

        // Buscar productos que contengan un texto
        List<Producto> findByNombreContaining(String nombre);

        // Buscar productos que contengan un texto ignorando mayusculas
        List<Producto> findByNombreContainingIgnoreCase(String nombre);

        // Buscar productos cuyo nombre comience con un texto
        List<Producto> findByNombreStartingWithIgnoreCase(String nombre);

        // Buscar productos cuyo nombre termine con un texto
        List<Producto> findByNombreEndingWithIgnoreCase(String nombre);

        // Buscar productos que no contengan un texto
        List<Producto> findByNombreNotContainingIgnoreCase(String nombre);

        // Buscar productos con un nombre diferente
        List<Producto> findByNombreNot(String nombre);


        // ==========================================
        // 2. BUSQUEDAS POR MARCA
        // ==========================================

        // Buscar por marca exacta
        List<Producto> findByMarca(String marca);

        // Buscar marca ignorando mayusculas
        List<Producto> findByMarcaIgnoreCase(String marca);

        // Buscar marcas que contengan un texto
        List<Producto> findByMarcaContainingIgnoreCase(String marca);

        // Buscar marcas que comiencen con un texto
        List<Producto> findByMarcaStartingWithIgnoreCase(String marca);

        // Buscar marcas que terminen con un texto
        List<Producto> findByMarcaEndingWithIgnoreCase(String marca);

        // Buscar productos de una marca diferente
        List<Producto> findByMarcaNot(String marca);

        // Buscar productos de varias marcas
        List<Producto> findByMarcaIn(List<String> marcas);

        // Excluir determinadas marcas
        List<Producto> findByMarcaNotIn(List<String> marcas);


        // ==========================================
        // 3. BUSQUEDAS POR PRECIO DE COMPRA
        // ==========================================

        // Precio de compra igual
        List<Producto> findByPrecioCompra(BigDecimal valor);

        // Precio de compra mayor
        List<Producto> findByPrecioCompraGreaterThan(BigDecimal valor);

        // Precio de compra mayor o igual
        List<Producto> findByPrecioCompraGreaterThanEqual(BigDecimal valor);

        // Precio de compra menor
        List<Producto> findByPrecioCompraLessThan(BigDecimal valor);

        // Precio de compra menor o igual
        List<Producto> findByPrecioCompraLessThanEqual(BigDecimal valor);

        // Precio de compra entre dos valores
        List<Producto> findByPrecioCompraBetween(
                BigDecimal minimo, BigDecimal maximo);

        // Precio de compra diferente
        List<Producto> findByPrecioCompraNot(BigDecimal valor);


        // ==========================================
        // 4. BUSQUEDAS POR PRECIO DE VENTA
        // ==========================================

        // Precio de venta igual
        List<Producto> findByPrecioVenta(BigDecimal valor);

        // Precio de venta mayor
        List<Producto> findByPrecioVentaGreaterThan(BigDecimal valor);

        // Precio de venta mayor o igual
        List<Producto> findByPrecioVentaGreaterThanEqual(BigDecimal valor);

        // Precio de venta menor
        List<Producto> findByPrecioVentaLessThan(BigDecimal valor);

        // Precio de venta menor o igual
        List<Producto> findByPrecioVentaLessThanEqual(BigDecimal valor);

        // Precio de venta entre dos valores
        List<Producto> findByPrecioVentaBetween(
                BigDecimal minimo, BigDecimal maximo);

        // Precio de venta diferente
        List<Producto> findByPrecioVentaNot(BigDecimal valor);


        // ==========================================
        // 5. BUSQUEDAS POR STOCK
        // ==========================================

        // Buscar por cantidad exacta de stock
        List<Producto> findByStock(Integer stock);

        // Stock mayor a una cantidad
        List<Producto> findByStockGreaterThan(Integer stock);

        // Stock mayor o igual
        List<Producto> findByStockGreaterThanEqual(Integer stock);

        // Stock menor a una cantidad
        List<Producto> findByStockLessThan(Integer stock);

        // Stock menor o igual
        List<Producto> findByStockLessThanEqual(Integer stock);

        // Stock entre dos cantidades
        List<Producto> findByStockBetween(Integer minimo, Integer maximo);

        // Stock diferente a una cantidad
        List<Producto> findByStockNot(Integer stock);


        // ==========================================
        // 6. OPERADORES LOGICOS Y FILTROS COMBINADOS
        // ==========================================

        // Buscar por nombre y marca
        List<Producto> findByNombreAndMarcaAllIgnoreCase(
                String nombre, String marca);

        // Buscar por nombre o marca
        List<Producto> findByNombreIgnoreCaseOrMarcaIgnoreCase(
                String nombre, String marca);

        // Buscar coincidencias parciales por nombre o marca
        List<Producto> findByNombreContainingIgnoreCaseOrMarcaContainingIgnoreCase(
                String nombre, String marca);

        // Buscar por marca y disponibilidad
        List<Producto> findByMarcaIgnoreCaseAndStockGreaterThan(
                String marca, Integer stock);

        // Buscar por marca y rango de precios
        List<Producto> findByMarcaIgnoreCaseAndPrecioVentaBetween(
                String marca, BigDecimal minimo, BigDecimal maximo);

        // Buscar por rango de precios y disponibilidad
        List<Producto> findByPrecioVentaBetweenAndStockGreaterThan(
                BigDecimal minimo, BigDecimal maximo, Integer stock);

        // Buscar por nombre, marca y disponibilidad
        List<Producto> findByNombreContainingIgnoreCaseAndMarcaIgnoreCaseAndStockGreaterThan(
                String nombre, String marca, Integer stock);

        // Buscar varios productos mediante una lista de IDs
        List<Producto> findByIdIn(List<Long> ids);

        // Excluir productos mediante una lista de IDs
        List<Producto> findByIdNotIn(List<Long> ids);


        // ==========================================
        // 7. VERIFICAR EXISTENCIA
        // ==========================================

        // Verificar si existe un producto por nombre
        boolean existsByNombreIgnoreCase(String nombre);

        // Verificar si existe una marca
        boolean existsByMarcaIgnoreCase(String marca);

        // Verificar si existe un producto con nombre y marca
        boolean existsByNombreAndMarcaAllIgnoreCase(
                String nombre, String marca);

        // Verificar si existe otro producto con el mismo nombre y marca
        boolean existsByNombreIgnoreCaseAndMarcaIgnoreCaseAndIdNot(
                String nombre, String marca, Long id);

        // Verificar si existen productos con determinada cantidad
        boolean existsByStockLessThanEqual(Integer stock);

        // Verificar disponibilidad de un producto
        boolean existsByIdAndStockGreaterThanEqual(
                Long id, Integer stock);


        // ==========================================
        // 8. CONTAR PRODUCTOS
        // ==========================================

        // Contar productos por marca
        long countByMarcaIgnoreCase(String marca);

        // Contar productos por nombre
        long countByNombreIgnoreCase(String nombre);

        // Contar productos con determinada cantidad
        long countByStock(Integer stock);

        // Contar productos con stock bajo
        long countByStockLessThanEqual(Integer stock);

        // Contar productos con stock superior a una cantidad
        long countByStockGreaterThan(Integer stock);

        // Contar productos dentro de un rango de precios
        long countByPrecioVentaBetween(
                BigDecimal minimo, BigDecimal maximo);

        // Contar productos disponibles de una marca
        long countByMarcaIgnoreCaseAndStockGreaterThan(
                String marca, Integer stock);


        // ==========================================
        // 9. ORDENAMIENTO
        // ==========================================

        // Ordenar alfabeticamente por nombre
        List<Producto> findAllByOrderByNombreAsc();

        // Ordenar por nombre de forma descendente
        List<Producto> findAllByOrderByNombreDesc();

        // Ordenar alfabeticamente por marca
        List<Producto> findAllByOrderByMarcaAsc();

        // Ordenar por precio de compra de menor a mayor
        List<Producto> findAllByOrderByPrecioCompraAsc();

        // Ordenar por precio de compra de mayor a menor
        List<Producto> findAllByOrderByPrecioCompraDesc();

        // Ordenar por precio de venta de menor a mayor
        List<Producto> findAllByOrderByPrecioVentaAsc();

        // Ordenar por precio de venta de mayor a menor
        List<Producto> findAllByOrderByPrecioVentaDesc();

        // Ordenar por menor stock
        List<Producto> findAllByOrderByStockAsc();

        // Ordenar por mayor stock
        List<Producto> findAllByOrderByStockDesc();

        // Buscar por marca y ordenar por precio
        List<Producto> findByMarcaIgnoreCaseOrderByPrecioVentaAsc(
                String marca);

        // Ordenar por marca y despues por precio
        List<Producto> findAllByOrderByMarcaAscPrecioVentaDesc();


        // ==========================================
        // 10. LIMITAR RESULTADOS (TOP / FIRST)
        // ==========================================

        // Obtener el producto mas caro
        Optional<Producto> findFirstByOrderByPrecioVentaDesc();

        // Obtener el producto mas barato
        Optional<Producto> findFirstByOrderByPrecioVentaAsc();

        // Obtener el producto con mayor stock
        Optional<Producto> findFirstByOrderByStockDesc();

        // Obtener el producto con menor stock
        Optional<Producto> findFirstByOrderByStockAsc();

        // Obtener los 5 productos mas caros
        List<Producto> findTop5ByOrderByPrecioVentaDesc();

        // Obtener los 5 productos mas baratos
        List<Producto> findTop5ByOrderByPrecioVentaAsc();

        // Obtener los 10 productos con mayor stock
        List<Producto> findTop10ByOrderByStockDesc();

        // Obtener los 10 productos con ID mas alto
        List<Producto> findTop10ByOrderByIdDesc();

        // Obtener los 5 productos mas baratos de una marca
        List<Producto> findTop5ByMarcaIgnoreCaseOrderByPrecioVentaAsc(
                String marca);


        // ==========================================
        // 11. PAGINACION
        // ==========================================

        // Buscar por nombre mediante paginas
        Page<Producto> findByNombreContainingIgnoreCase(
                String nombre, Pageable pageable);

        // Buscar por marca mediante paginas
        Page<Producto> findByMarcaIgnoreCase(
                String marca, Pageable pageable);

        // Buscar productos disponibles mediante paginas
        Page<Producto> findByStockGreaterThan(
                Integer stock, Pageable pageable);

        // Buscar por rango de precios mediante paginas
        Page<Producto> findByPrecioVentaBetween(
                BigDecimal minimo, BigDecimal maximo, Pageable pageable);


        // ==========================================
        // 12. JPQL - CONSULTAS DE INVENTARIO
        // ==========================================

        // Obtener productos agotados
        @Query("SELECT p FROM Producto p WHERE p.stock = 0")
        List<Producto> buscarProductosAgotados();

        // Obtener productos disponibles
        @Query("SELECT p FROM Producto p WHERE p.stock > 0")
        List<Producto> buscarProductosDisponibles();

        // Obtener productos con stock bajo pero disponibles
        @Query("""
            SELECT p FROM Producto p
            WHERE p.stock > 0 AND p.stock <= :limite
            ORDER BY p.stock ASC
            """)
        List<Producto> buscarStockBajo(@Param("limite") Integer limite);

        // Obtener todas las marcas sin repetir
        @Query("SELECT DISTINCT p.marca FROM Producto p ORDER BY p.marca")
        List<String> obtenerMarcas();

        // Obtener la cantidad total de unidades en inventario
        @Query("SELECT COALESCE(SUM(p.stock), 0) FROM Producto p")
        Long obtenerStockTotal();

        // Obtener la cantidad de unidades de una marca
        @Query("""
            SELECT COALESCE(SUM(p.stock), 0)
            FROM Producto p
            WHERE LOWER(p.marca) = LOWER(:marca)
            """)
        Long obtenerStockTotalPorMarca(@Param("marca") String marca);


        // ==========================================
        // 13. JPQL - PRECIOS Y RENTABILIDAD
        // ==========================================

        // Productos que generan ganancia bruta por unidad
        @Query("""
            SELECT p FROM Producto p
            WHERE p.precioVenta > p.precioCompra
            """)
        List<Producto> buscarProductosRentables();

        // Productos que generan perdida por unidad
        @Query("""
            SELECT p FROM Producto p
            WHERE p.precioVenta < p.precioCompra
            """)
        List<Producto> buscarProductosConPerdida();

        // Productos vendidos al mismo precio de compra
        @Query("""
            SELECT p FROM Producto p
            WHERE p.precioVenta = p.precioCompra
            """)
        List<Producto> buscarProductosSinGanancia();

        // Calcular ganancia bruta por unidad de un producto
        @Query("""
            SELECT p.precioVenta - p.precioCompra
            FROM Producto p
            WHERE p.id = :id
            """)
        Optional<BigDecimal> calcularGananciaUnitaria(
                @Param("id") Long id);

        // Buscar productos con una ganancia minima
        @Query("""
            SELECT p FROM Producto p
            WHERE (p.precioVenta - p.precioCompra) >= :ganancia
            """)
        List<Producto> buscarPorGananciaMinima(
                @Param("ganancia") BigDecimal ganancia);

        // Buscar productos con un margen minimo sobre el costo
        // Ejemplo: 0.20 representa un 20% sobre el costo
        @Query("""
            SELECT p FROM Producto p
            WHERE p.precioCompra > 0
            AND (p.precioVenta - p.precioCompra)
                >= p.precioCompra * :porcentaje
            """)
        List<Producto> buscarPorRentabilidadMinima(
                @Param("porcentaje") BigDecimal porcentaje);

        // Ordenar productos por mayor ganancia unitaria
        @Query("""
            SELECT p FROM Producto p
            ORDER BY (p.precioVenta - p.precioCompra) DESC
            """)
        List<Producto> ordenarPorGananciaDesc();


        // ==========================================
        // 14. JPQL - FUNCIONES ESTADISTICAS
        // ==========================================

        // Promedio de precios de compra
        @Query("SELECT AVG(p.precioCompra) FROM Producto p")
        Optional<Double> obtenerPromedioPrecioCompra();

        // Promedio de precios de venta
        @Query("SELECT AVG(p.precioVenta) FROM Producto p")
        Optional<Double> obtenerPromedioPrecioVenta();

        // Obtener el precio de venta mas alto
        @Query("SELECT MAX(p.precioVenta) FROM Producto p")
        Optional<BigDecimal> obtenerPrecioVentaMaximo();

        // Obtener el precio de venta mas bajo
        @Query("SELECT MIN(p.precioVenta) FROM Producto p")
        Optional<BigDecimal> obtenerPrecioVentaMinimo();

        // Obtener el promedio de stock
        @Query("SELECT AVG(p.stock) FROM Producto p")
        Optional<Double> obtenerPromedioStock();

        // Contar la cantidad de marcas diferentes
        @Query("SELECT COUNT(DISTINCT p.marca) FROM Producto p")
        Long contarMarcas();


        // ==========================================
        // 15. HQL - VALOR ECONOMICO DEL INVENTARIO
        // Extensiones soportadas por Hibernate
        // ==========================================

        // Calcular el dinero invertido en el inventario actual
        @Query("""
            SELECT SUM(p.precioCompra * p.stock)
            FROM Producto p
            """)
        Optional<BigDecimal> calcularValorTotalCompra();

        // Calcular el valor potencial de venta del inventario
        @Query("""
            SELECT SUM(p.precioVenta * p.stock)
            FROM Producto p
            """)
        Optional<BigDecimal> calcularValorTotalVenta();

        // Calcular la ganancia bruta potencial del inventario
        @Query("""
            SELECT SUM((p.precioVenta - p.precioCompra) * p.stock)
            FROM Producto p
            """)
        Optional<BigDecimal> calcularGananciaTotalPotencial();

        // Calcular el valor del inventario por marca
        @Query("""
            SELECT SUM(p.precioCompra * p.stock)
            FROM Producto p
            WHERE LOWER(p.marca) = LOWER(:marca)
            """)
        Optional<BigDecimal> calcularInversionPorMarca(
                @Param("marca") String marca);


        // ==========================================
        // 16. JPQL - AGRUPACIONES (GROUP BY / HAVING)
        // ==========================================

        // Contar productos agrupados por marca
        @Query("""
            SELECT p.marca, COUNT(p)
            FROM Producto p
            GROUP BY p.marca
            ORDER BY COUNT(p) DESC
            """)
        List<Object[]> contarProductosAgrupadosPorMarca();

        // Obtener el stock total agrupado por marca
        @Query("""
            SELECT p.marca, SUM(p.stock)
            FROM Producto p
            GROUP BY p.marca
            """)
        List<Object[]> obtenerStockAgrupadoPorMarca();

        // Obtener promedio del precio de venta por marca
        @Query("""
            SELECT p.marca, AVG(p.precioVenta)
            FROM Producto p
            GROUP BY p.marca
            """)
        List<Object[]> obtenerPrecioPromedioPorMarca();

        // Buscar marcas con una cantidad minima de productos
        @Query("""
            SELECT p.marca, COUNT(p)
            FROM Producto p
            GROUP BY p.marca
            HAVING COUNT(p) >= :cantidad
            """)
        List<Object[]> buscarMarcasConMinimoProductos(
                @Param("cantidad") Long cantidad);

        // Generar un resumen del inventario por marca
        @Query("""
            SELECT p.marca, COUNT(p), SUM(p.stock),
                   MIN(p.precioVenta), MAX(p.precioVenta),
                   AVG(p.precioVenta)
            FROM Producto p
            GROUP BY p.marca
            """)
        List<Object[]> obtenerResumenPorMarca();


        // ==========================================
        // 17. JPQL - SUBCONSULTAS
        // ==========================================

        // Productos con precio superior al promedio general
        @Query("""
            SELECT p FROM Producto p
            WHERE p.precioVenta >
                (SELECT AVG(p2.precioVenta) FROM Producto p2)
            """)
        List<Producto> buscarProductosSobrePrecioPromedio();

        // Productos con precio inferior al promedio general
        @Query("""
            SELECT p FROM Producto p
            WHERE p.precioVenta <
                (SELECT AVG(p2.precioVenta) FROM Producto p2)
            """)
        List<Producto> buscarProductosBajoPrecioPromedio();

        // Productos con stock inferior al promedio
        @Query("""
            SELECT p FROM Producto p
            WHERE p.stock <
                (SELECT AVG(p2.stock) FROM Producto p2)
            """)
        List<Producto> buscarProductosBajoStockPromedio();

        // Obtener todos los productos con el precio maximo
        @Query("""
            SELECT p FROM Producto p
            WHERE p.precioVenta =
                (SELECT MAX(p2.precioVenta) FROM Producto p2)
            """)
        List<Producto> buscarProductosMasCaros();

        // Obtener los productos mas caros de cada marca
        @Query("""
            SELECT p FROM Producto p
            WHERE p.precioVenta = (
                SELECT MAX(p2.precioVenta)
                FROM Producto p2
                WHERE p2.marca = p.marca
            )
            """)
        List<Producto> buscarProductoMasCaroPorMarca();


        // ==========================================
        // 18. JPQL - FILTROS DINAMICOS
        // ==========================================

        // Buscar productos aplicando filtros opcionales
        @Query("""
            SELECT p FROM Producto p
            WHERE (:nombre IS NULL OR
                LOWER(p.nombre) LIKE
                LOWER(CONCAT(CONCAT('%', :nombre), '%')))
            AND (:marca IS NULL OR
                LOWER(p.marca) = LOWER(:marca))
            AND (:precioMin IS NULL OR
                p.precioVenta >= :precioMin)
            AND (:precioMax IS NULL OR
                p.precioVenta <= :precioMax)
            AND (:stockMin IS NULL OR
                p.stock >= :stockMin)
            """)
        Page<Producto> buscarConFiltros(
                @Param("nombre") String nombre,
                @Param("marca") String marca,
                @Param("precioMin") BigDecimal precioMin,
                @Param("precioMax") BigDecimal precioMax,
                @Param("stockMin") Integer stockMin,
                Pageable pageable);


        // ==========================================
        // 19. JPQL - ACTUALIZACIONES
        // ==========================================

        // Aumentar stock de un producto
        @Transactional
        @Modifying(clearAutomatically = true, flushAutomatically = true)
        @Query("""
            UPDATE Producto p
            SET p.stock = p.stock + :cantidad
            WHERE p.id = :id AND :cantidad > 0
            """)
        int aumentarStock(
                @Param("id") Long id,
                @Param("cantidad") Integer cantidad);

        // Descontar stock evitando cantidades negativas
        @Transactional
        @Modifying(clearAutomatically = true, flushAutomatically = true)
        @Query("""
            UPDATE Producto p
            SET p.stock = p.stock - :cantidad
            WHERE p.id = :id
            AND :cantidad > 0
            AND p.stock >= :cantidad
            """)
        int disminuirStock(
                @Param("id") Long id,
                @Param("cantidad") Integer cantidad);

        // Actualizar precio de venta
        @Transactional
        @Modifying(clearAutomatically = true, flushAutomatically = true)
        @Query("""
            UPDATE Producto p
            SET p.precioVenta = :precio
            WHERE p.id = :id AND :precio >= 0
            """)
        int actualizarPrecioVenta(
                @Param("id") Long id,
                @Param("precio") BigDecimal precio);

        // Actualizar precio de compra
        @Transactional
        @Modifying(clearAutomatically = true, flushAutomatically = true)
        @Query("""
            UPDATE Producto p
            SET p.precioCompra = :precio
            WHERE p.id = :id AND :precio >= 0
            """)
        int actualizarPrecioCompra(
                @Param("id") Long id,
                @Param("precio") BigDecimal precio);

        // Actualizar precios de venta de una marca mediante un factor
        @Transactional
        @Modifying(clearAutomatically = true, flushAutomatically = true)
        @Query("""
            UPDATE Producto p
            SET p.precioVenta = p.precioVenta * :factor
            WHERE LOWER(p.marca) = LOWER(:marca)
            AND :factor > 0
            """)
        int actualizarPreciosPorMarca(
                @Param("marca") String marca,
                @Param("factor") BigDecimal factor);

    }


