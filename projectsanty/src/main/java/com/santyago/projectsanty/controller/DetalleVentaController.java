package com.santyago.projectsanty.controller;

import com.santyago.projectsanty.dto.request.DetalleVentaRequestDto;
import com.santyago.projectsanty.dto.response.DetalleVentaResponseDto;
import com.santyago.projectsanty.service.DetalleVentaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "DETALLE VENTA", description = "GESTIÓN DE DETALLES DE VENTA")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/detalle")
public class DetalleVentaController {

    private final DetalleVentaService detalleVentaService;

    // Crear detalle de venta
    @Operation(
            summary = "CREAR NUEVO DETALLE DE VENTA",
            description = "Permite registrar un nuevo detalle asociado a una venta y un producto"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "201", description = "DETALLE DE VENTA CREADO CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "DATOS INVÁLIDOS, REVISAR @Valid DEL DTO"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @PostMapping
    public ResponseEntity<DetalleVentaResponseDto> crear(@Valid @RequestBody DetalleVentaRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(detalleVentaService.guardar(dto));
    }


    // Actualizar detalle de venta
    @Operation(
            summary = "ACTUALIZAR DETALLE DE VENTA",
            description = "Permite actualizar los datos de un detalle de venta mediante su ID"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "DETALLE DE VENTA ACTUALIZADO CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "DATOS INVÁLIDOS, REVISAR @Valid DEL DTO"),
                    @ApiResponse(responseCode = "404", description = "DETALLE DE VENTA NO ENCONTRADO"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<DetalleVentaResponseDto> update(@Valid @RequestBody DetalleVentaRequestDto dto, @PathVariable Long id) {
        return ResponseEntity.ok().body(detalleVentaService.actualizar(dto, id));
    }


    // Listar todos los detalles de venta
    @Operation(
            summary = "LISTAR TODOS LOS DETALLES DE VENTA",
            description = "Permite consultar todos los detalles de venta registrados en la base de datos"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "DETALLES DE VENTA CONSULTADOS CORRECTAMENTE"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @GetMapping
    public ResponseEntity<List<DetalleVentaResponseDto>> listar() {
        return ResponseEntity.ok(detalleVentaService.listar());
    }


    // Buscar detalle de venta por ID
    @Operation(
            summary = "BUSCAR DETALLE DE VENTA POR ID",
            description = "Permite consultar un detalle de venta mediante su identificador"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "DETALLE DE VENTA ENCONTRADO CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "ID INVÁLIDO"),
                    @ApiResponse(responseCode = "404", description = "DETALLE DE VENTA NO ENCONTRADO"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<DetalleVentaResponseDto> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok(detalleVentaService.buscarId(id));
    }


    // Buscar detalles de venta por subtotal mayor que
    @Operation(
            summary = "BUSCAR DETALLES DE VENTA POR SUBTOTAL",
            description = "Permite consultar los detalles de venta cuyo subtotal sea mayor al valor ingresado"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "CONSULTA REALIZADA CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "VALOR INGRESADO INVÁLIDO"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @GetMapping("/subtotal")
    public ResponseEntity<List<DetalleVentaResponseDto>> buscarSubtotalMayorQue(@RequestParam BigDecimal valor) {
        return ResponseEntity.ok(detalleVentaService.filtrarSubtotalMayorQue(valor));
    }


    // Buscar detalles por venta
    @Operation(
            summary = "BUSCAR DETALLES POR VENTA",
            description = "Permite consultar todos los detalles asociados al ID de una venta"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "CONSULTA REALIZADA CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "ID DE LA VENTA INVÁLIDO"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @GetMapping("/venta")
    public ResponseEntity<List<DetalleVentaResponseDto>> buscarPorVenta(@RequestParam Long venta) {
        return ResponseEntity.ok(detalleVentaService.filtrarPorVenta(venta));
    }


    // Eliminar detalle de venta
    @Operation(
            summary = "ELIMINAR DETALLE DE VENTA",
            description = "Permite eliminar un detalle de venta de la base de datos mediante su ID"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "204", description = "DETALLE DE VENTA ELIMINADO CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "ID INVÁLIDO"),
                    @ApiResponse(responseCode = "404", description = "DETALLE DE VENTA NO ENCONTRADO"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        detalleVentaService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}