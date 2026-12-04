package com.santyago.projectsanty.repository;

import com.santyago.projectsanty.model.Venta;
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
public interface VentaRepository extends JpaRepository<Venta, Long> {

    // ==========================================
    // 1. BUSQUEDAS POR CLIENTE
    // ==========================================

    // Buscar todas las ventas de un cliente
    List<Venta> findByCliente(Long cliente);

    // Buscar ventas de clientes diferentes al indicado
    List<Venta> findByClienteNot(Long cliente);

    // Buscar ventas de varios clientes
    List<Venta> findByClienteIn(List<Long> clientes);

    // Excluir ventas de determinados clientes
    List<Venta> findByClienteNotIn(List<Long> clientes);


    // ==========================================
    // 2. BUSQUEDAS POR TOTAL DE VENTA
    // ==========================================

    // Buscar ventas con un total exacto
    List<Venta> findByTotal(BigDecimal total);

    // Buscar ventas con un total mayor
    List<Venta> findByTotalGreaterThan(BigDecimal total);

    // Buscar ventas con un total mayor o igual
    List<Venta> findByTotalGreaterThanEqual(BigDecimal total);

    // Buscar ventas con un total menor
    List<Venta> findByTotalLessThan(BigDecimal total);

    // Buscar ventas con un total menor o igual
    List<Venta> findByTotalLessThanEqual(BigDecimal total);

    // Buscar ventas dentro de un rango de valores
    List<Venta> findByTotalBetween(
            BigDecimal minimo, BigDecimal maximo);

    // Buscar ventas con un total diferente
    List<Venta> findByTotalNot(BigDecimal total);

    // Buscar ventas con determinados valores totales
    List<Venta> findByTotalIn(List<BigDecimal> totales);

    // Excluir ventas con determinados valores totales
    List<Venta> findByTotalNotIn(List<BigDecimal> totales);


    // ==========================================
    // 3. BUSQUEDAS POR VUELTOS
    // ==========================================

    // Buscar ventas con un valor exacto de vueltos
    List<Venta> findByVueltos(BigDecimal vueltos);

    // Buscar ventas con vueltos mayores
    List<Venta> findByVueltosGreaterThan(BigDecimal vueltos);

    // Buscar ventas con vueltos mayores o iguales
    List<Venta> findByVueltosGreaterThanEqual(BigDecimal vueltos);

    // Buscar ventas con vueltos menores
    List<Venta> findByVueltosLessThan(BigDecimal vueltos);

    // Buscar ventas con vueltos menores o iguales
    List<Venta> findByVueltosLessThanEqual(BigDecimal vueltos);

    // Buscar ventas con vueltos dentro de un rango
    List<Venta> findByVueltosBetween(
            BigDecimal minimo, BigDecimal maximo);

    // Buscar ventas con vueltos diferentes al valor indicado
    List<Venta> findByVueltosNot(BigDecimal vueltos);


    // ==========================================
    // 4. OPERADORES LOGICOS Y FILTROS COMBINADOS
    // ==========================================

    // Buscar ventas de un cliente con un total exacto
    List<Venta> findByClienteAndTotal(
            Long cliente, BigDecimal total);

    // Buscar ventas de un cliente superiores a un valor
    List<Venta> findByClienteAndTotalGreaterThan(
            Long cliente, BigDecimal total);

    // Buscar ventas de un cliente inferiores a un valor
    List<Venta> findByClienteAndTotalLessThan(
            Long cliente, BigDecimal total);

    // Buscar ventas de un cliente dentro de un rango
    List<Venta> findByClienteAndTotalBetween(
            Long cliente, BigDecimal minimo, BigDecimal maximo);

    // Buscar ventas de un cliente con determinados vueltos
    List<Venta> findByClienteAndVueltos(
            Long cliente, BigDecimal vueltos);

    // Buscar ventas de un cliente con vueltos superiores
    List<Venta> findByClienteAndVueltosGreaterThan(
            Long cliente, BigDecimal vueltos);

    // Buscar por cliente o total de venta
    List<Venta> findByClienteOrTotal(
            Long cliente, BigDecimal total);

    // Buscar ventas con total y vueltos superiores
    List<Venta> findByTotalGreaterThanAndVueltosGreaterThan(
            BigDecimal total, BigDecimal vueltos);

    // Buscar ventas por rango de total y minimo de vueltos
    List<Venta> findByTotalBetweenAndVueltosGreaterThan(
            BigDecimal minimo,
            BigDecimal maximo,
            BigDecimal vueltos);

    // Buscar ventas por cliente, total minimo y vueltos maximos
    List<Venta> findByClienteAndTotalGreaterThanEqualAndVueltosLessThanEqual(
            Long cliente,
            BigDecimal total,
            BigDecimal vueltos);

    // Buscar ventas mediante una lista de IDs
    List<Venta> findByIdIn(List<Long> ids);

    // Excluir ventas mediante una lista de IDs
    List<Venta> findByIdNotIn(List<Long> ids);


    // ==========================================
    // 5. VERIFICAR EXISTENCIA
    // ==========================================

    // Verificar si un cliente ha realizado compras
    boolean existsByCliente(Long cliente);

    // Verificar si existe una venta con determinado total
    boolean existsByTotal(BigDecimal total);

    // Verificar si existe una venta superior a un valor
    boolean existsByTotalGreaterThan(BigDecimal total);

    // Verificar si existe una venta con determinados vueltos
    boolean existsByVueltos(BigDecimal vueltos);

    // Verificar si un cliente realizo una compra superior
    boolean existsByClienteAndTotalGreaterThan(
            Long cliente, BigDecimal total);

    // Verificar si un cliente tiene ventas dentro de un rango
    boolean existsByClienteAndTotalBetween(
            Long cliente, BigDecimal minimo, BigDecimal maximo);


    // ==========================================
    // 6. CONTAR VENTAS
    // ==========================================

    // Contar todas las ventas de un cliente
    long countByCliente(Long cliente);

    // Contar ventas con un total exacto
    long countByTotal(BigDecimal total);

    // Contar ventas superiores a determinado valor
    long countByTotalGreaterThan(BigDecimal total);

    // Contar ventas inferiores a determinado valor
    long countByTotalLessThan(BigDecimal total);

    // Contar ventas dentro de un rango
    long countByTotalBetween(
            BigDecimal minimo, BigDecimal maximo);

    // Contar ventas con determinados vueltos
    long countByVueltos(BigDecimal vueltos);

    // Contar ventas con vueltos superiores
    long countByVueltosGreaterThan(BigDecimal vueltos);

    // Contar ventas superiores a un valor de un cliente
    long countByClienteAndTotalGreaterThan(
            Long cliente, BigDecimal total);


    // ==========================================
    // 7. ORDENAMIENTO
    // ==========================================

    // Ordenar ventas por ID ascendente
    List<Venta> findAllByOrderByIdAsc();

    // Ordenar ventas por ID descendente
    List<Venta> findAllByOrderByIdDesc();

    // Ordenar ventas de menor a mayor valor
    List<Venta> findAllByOrderByTotalAsc();

    // Ordenar ventas de mayor a menor valor
    List<Venta> findAllByOrderByTotalDesc();

    // Ordenar ventas por menores vueltos
    List<Venta> findAllByOrderByVueltosAsc();

    // Ordenar ventas por mayores vueltos
    List<Venta> findAllByOrderByVueltosDesc();

    // Ordenar ventas por identificador del cliente
    List<Venta> findAllByOrderByClienteAsc();

    // Ordenar las ventas de un cliente por ID
    List<Venta> findByClienteOrderByIdDesc(Long cliente);

    // Ordenar las ventas de un cliente de mayor a menor valor
    List<Venta> findByClienteOrderByTotalDesc(Long cliente);

    // Ordenar por total y posteriormente por vueltos
    List<Venta> findAllByOrderByTotalDescVueltosAsc();


    // ==========================================
    // 8. LIMITAR RESULTADOS (TOP / FIRST)
    // ==========================================

    // Obtener la venta con mayor valor
    Optional<Venta> findFirstByOrderByTotalDesc();

    // Obtener la venta con menor valor
    Optional<Venta> findFirstByOrderByTotalAsc();

    // Obtener la venta con mayores vueltos
    Optional<Venta> findFirstByOrderByVueltosDesc();

    // Obtener la venta con menores vueltos
    Optional<Venta> findFirstByOrderByVueltosAsc();

    // Obtener la venta con el ID mas alto
    Optional<Venta> findFirstByOrderByIdDesc();

    // Obtener la venta con el ID mas bajo
    Optional<Venta> findFirstByOrderByIdAsc();

    // Obtener las 5 ventas de mayor valor
    List<Venta> findTop5ByOrderByTotalDesc();

    // Obtener las 5 ventas de menor valor
    List<Venta> findTop5ByOrderByTotalAsc();

    // Obtener las 10 ventas con ID mas alto
    List<Venta> findTop10ByOrderByIdDesc();

    // Obtener las 5 ventas con mayores vueltos
    List<Venta> findTop5ByOrderByVueltosDesc();

    // Obtener las 5 ventas de mayor valor de un cliente
    List<Venta> findTop5ByClienteOrderByTotalDesc(
            Long cliente);

    // Obtener la venta de mayor valor de un cliente
    Optional<Venta> findFirstByClienteOrderByTotalDesc(
            Long cliente);

    // Obtener la venta con el ID mas alto de un cliente
    Optional<Venta> findFirstByClienteOrderByIdDesc(
            Long cliente);


    // ==========================================
    // 9. PAGINACION
    // ==========================================

    // Obtener las ventas de un cliente por paginas
    Page<Venta> findByCliente(
            Long cliente, Pageable pageable);

    // Obtener ventas por total minimo y paginas
    Page<Venta> findByTotalGreaterThanEqual(
            BigDecimal total, Pageable pageable);

    // Obtener ventas por rango de valores y paginas
    Page<Venta> findByTotalBetween(
            BigDecimal minimo,
            BigDecimal maximo,
            Pageable pageable);

    // Obtener ventas con determinados vueltos por paginas
    Page<Venta> findByVueltos(
            BigDecimal vueltos, Pageable pageable);


    // ==========================================
    // 10. JPQL - CONSULTAS GENERALES
    // ==========================================

    // Buscar todas las ventas sin vueltos
    @Query("SELECT v FROM Venta v WHERE v.vueltos = 0")
    List<Venta> buscarVentasSinVueltos();

    // Buscar todas las ventas con vueltos
    @Query("SELECT v FROM Venta v WHERE v.vueltos > 0")
    List<Venta> buscarVentasConVueltos();

    // Buscar ventas con un total positivo
    @Query("SELECT v FROM Venta v WHERE v.total > 0")
    List<Venta> buscarVentasConTotalPositivo();

    // Obtener los identificadores de clientes sin repetir
    @Query("""
            SELECT DISTINCT v.cliente
            FROM Venta v
            ORDER BY v.cliente ASC
            """)
    List<Long> obtenerClientes();

    // Buscar ventas con valores negativos o total igual a cero
    @Query("""
            SELECT v FROM Venta v
            WHERE v.total <= 0 OR v.vueltos < 0
            """)
    List<Venta> buscarVentasConValoresInvalidos();


    // ==========================================
    // 11. JPQL - CALCULOS ECONOMICOS
    // ==========================================

    // Calcular el valor acumulado de todas las ventas
    @Query("""
            SELECT COALESCE(SUM(v.total), 0)
            FROM Venta v
            """)
    BigDecimal calcularTotalVentas();

    // Calcular el total de vueltos entregados
    @Query("""
            SELECT COALESCE(SUM(v.vueltos), 0)
            FROM Venta v
            """)
    BigDecimal calcularTotalVueltos();

    // Calcular el dinero gastado por un cliente
    @Query("""
            SELECT COALESCE(SUM(v.total), 0)
            FROM Venta v
            WHERE v.cliente = :cliente
            """)
    BigDecimal calcularTotalVentasPorCliente(
            @Param("cliente") Long cliente);

    // Calcular los vueltos entregados a un cliente
    @Query("""
            SELECT COALESCE(SUM(v.vueltos), 0)
            FROM Venta v
            WHERE v.cliente = :cliente
            """)
    BigDecimal calcularTotalVueltosPorCliente(
            @Param("cliente") Long cliente);

    // Calcular el dinero recibido antes de entregar los vueltos
    @Query("""
            SELECT v.total + v.vueltos
            FROM Venta v
            WHERE v.id = :id
            """)
    Optional<BigDecimal> calcularDineroRecibido(
            @Param("id") Long id);

    // Calcular todo el dinero recibido antes de dar los vueltos
    @Query("""
            SELECT COALESCE(SUM(v.total), 0)
                 + COALESCE(SUM(v.vueltos), 0)
            FROM Venta v
            """)
    BigDecimal calcularDineroRecibidoTotal();

    // Calcular el dinero recibido de un determinado cliente
    @Query("""
            SELECT COALESCE(SUM(v.total), 0)
                 + COALESCE(SUM(v.vueltos), 0)
            FROM Venta v
            WHERE v.cliente = :cliente
            """)
    BigDecimal calcularDineroRecibidoPorCliente(
            @Param("cliente") Long cliente);


    // ==========================================
    // 12. JPQL - FUNCIONES ESTADISTICAS
    // ==========================================

    // Calcular el promedio general de ventas
    @Query("SELECT AVG(v.total) FROM Venta v")
    Optional<Double> obtenerPromedioVentas();

    // Calcular el promedio de vueltos
    @Query("SELECT AVG(v.vueltos) FROM Venta v")
    Optional<Double> obtenerPromedioVueltos();

    // Obtener el valor de la venta mas alta
    @Query("SELECT MAX(v.total) FROM Venta v")
    Optional<BigDecimal> obtenerVentaMaxima();

    // Obtener el valor de la venta mas baja
    @Query("SELECT MIN(v.total) FROM Venta v")
    Optional<BigDecimal> obtenerVentaMinima();

    // Obtener el valor maximo de vueltos
    @Query("SELECT MAX(v.vueltos) FROM Venta v")
    Optional<BigDecimal> obtenerVueltosMaximos();

    // Obtener el valor minimo de vueltos
    @Query("SELECT MIN(v.vueltos) FROM Venta v")
    Optional<BigDecimal> obtenerVueltosMinimos();

    // Contar cuantos clientes diferentes han comprado
    @Query("SELECT COUNT(DISTINCT v.cliente) FROM Venta v")
    Long contarClientesDiferentes();

    // Obtener el promedio de ventas de un cliente
    @Query("""
            SELECT AVG(v.total)
            FROM Venta v
            WHERE v.cliente = :cliente
            """)
    Optional<Double> obtenerPromedioVentasPorCliente(
            @Param("cliente") Long cliente);

    // Obtener la compra mas alta de un cliente
    @Query("""
            SELECT MAX(v.total)
            FROM Venta v
            WHERE v.cliente = :cliente
            """)
    Optional<BigDecimal> obtenerVentaMaximaPorCliente(
            @Param("cliente") Long cliente);

    // Obtener la compra mas baja de un cliente
    @Query("""
            SELECT MIN(v.total)
            FROM Venta v
            WHERE v.cliente = :cliente
            """)
    Optional<BigDecimal> obtenerVentaMinimaPorCliente(
            @Param("cliente") Long cliente);


    // ==========================================
    // 13. JPQL - AGRUPACIONES (GROUP BY)
    // ==========================================

    // Contar la cantidad de ventas realizadas por cliente
    @Query("""
            SELECT v.cliente, COUNT(v) AS cantidad
            FROM Venta v
            GROUP BY v.cliente
            ORDER BY cantidad DESC
            """)
    List<Object[]> contarVentasAgrupadasPorCliente();

    // Obtener el dinero gastado por cada cliente
    @Query("""
            SELECT v.cliente, SUM(v.total) AS acumulado
            FROM Venta v
            GROUP BY v.cliente
            ORDER BY acumulado DESC
            """)
    List<Object[]> obtenerTotalAgrupadoPorCliente();

    // Obtener el total de vueltos por cada cliente
    @Query("""
            SELECT v.cliente, SUM(v.vueltos)
            FROM Venta v
            GROUP BY v.cliente
            """)
    List<Object[]> obtenerVueltosAgrupadosPorCliente();

    // Obtener el promedio de compras por cliente
    @Query("""
            SELECT v.cliente, AVG(v.total)
            FROM Venta v
            GROUP BY v.cliente
            """)
    List<Object[]> obtenerPromedioAgrupadoPorCliente();

    // Obtener la compra maxima y minima de cada cliente
    @Query("""
            SELECT v.cliente, MAX(v.total), MIN(v.total)
            FROM Venta v
            GROUP BY v.cliente
            """)
    List<Object[]> obtenerMaximoYMinimoPorCliente();

    // Generar un resumen comercial de cada cliente
    @Query("""
            SELECT v.cliente,
                   COUNT(v),
                   SUM(v.total),
                   SUM(v.vueltos),
                   AVG(v.total),
                   MAX(v.total),
                   MIN(v.total)
            FROM Venta v
            GROUP BY v.cliente
            """)
    List<Object[]> obtenerResumenPorCliente();


    // ==========================================
    // 14. JPQL - FILTRAR AGRUPACIONES (HAVING)
    // ==========================================

    // Buscar clientes que tengan un minimo de compras
    @Query("""
            SELECT v.cliente, COUNT(v)
            FROM Venta v
            GROUP BY v.cliente
            HAVING COUNT(v) >= :cantidad
            """)
    List<Object[]> buscarClientesConMinimoCompras(
            @Param("cantidad") Long cantidad);

    // Buscar clientes que hayan gastado mas de un valor
    @Query("""
            SELECT v.cliente, SUM(v.total) AS acumulado
            FROM Venta v
            GROUP BY v.cliente
            HAVING SUM(v.total) >= :total
            ORDER BY acumulado DESC
            """)
    List<Object[]> buscarClientesPorGastoMinimo(
            @Param("total") BigDecimal total);

    // Buscar clientes con un promedio minimo de compras
    @Query("""
            SELECT v.cliente, AVG(v.total)
            FROM Venta v
            GROUP BY v.cliente
            HAVING AVG(v.total) >= :promedio
            """)
    List<Object[]> buscarClientesPorPromedioMinimo(
            @Param("promedio") Double promedio);

    // Buscar clientes frecuentes con un gasto minimo
    @Query("""
            SELECT v.cliente, COUNT(v), SUM(v.total)
            FROM Venta v
            GROUP BY v.cliente
            HAVING COUNT(v) >= :cantidad
            AND SUM(v.total) >= :total
            """)
    List<Object[]> buscarClientesFrecuentes(
            @Param("cantidad") Long cantidad,
            @Param("total") BigDecimal total);


    // ==========================================
    // 15. JPQL - SUBCONSULTAS
    // ==========================================

    // Buscar ventas superiores al promedio general
    @Query("""
            SELECT v FROM Venta v
            WHERE v.total >
                (SELECT AVG(v2.total) FROM Venta v2)
            """)
    List<Venta> buscarVentasSobrePromedio();

    // Buscar ventas inferiores al promedio general
    @Query("""
            SELECT v FROM Venta v
            WHERE v.total <
                (SELECT AVG(v2.total) FROM Venta v2)
            """)
    List<Venta> buscarVentasBajoPromedio();

    // Buscar todas las ventas con el valor maximo
    @Query("""
            SELECT v FROM Venta v
            WHERE v.total =
                (SELECT MAX(v2.total) FROM Venta v2)
            """)
    List<Venta> buscarVentasMasAltas();

    // Buscar todas las ventas con el valor minimo
    @Query("""
            SELECT v FROM Venta v
            WHERE v.total =
                (SELECT MIN(v2.total) FROM Venta v2)
            """)
    List<Venta> buscarVentasMasBajas();

    // Obtener la compra mas alta de cada cliente
    @Query("""
            SELECT v FROM Venta v
            WHERE v.total = (
                SELECT MAX(v2.total)
                FROM Venta v2
                WHERE v2.cliente = v.cliente
            )
            """)
    List<Venta> buscarVentaMasAltaPorCliente();

    // Obtener la compra mas baja de cada cliente
    @Query("""
            SELECT v FROM Venta v
            WHERE v.total = (
                SELECT MIN(v2.total)
                FROM Venta v2
                WHERE v2.cliente = v.cliente
            )
            """)
    List<Venta> buscarVentaMasBajaPorCliente();

    // Buscar ventas superiores al promedio del propio cliente
    @Query("""
            SELECT v FROM Venta v
            WHERE v.total > (
                SELECT AVG(v2.total)
                FROM Venta v2
                WHERE v2.cliente = v.cliente
            )
            """)
    List<Venta> buscarVentasSobrePromedioPorCliente();
}
