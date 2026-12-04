package com.santyago.projectsanty.controller;

import com.santyago.projectsanty.dto.request.VentaRequestDto;
import com.santyago.projectsanty.dto.response.VentaResponseDto;
import com.santyago.projectsanty.service.VentaService;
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

@Tag(name = "VENTA", description = "GESTIÓN DE VENTAS")
@RestController
@RequestMapping("/api/venta")
@RequiredArgsConstructor
public class VentaController {

    private final VentaService ventaService;

    // Crear venta
    @Operation(
            summary = "CREAR NUEVA VENTA",
            description = "Permite registrar una nueva venta en la base de datos"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "201", description = "VENTA CREADA CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "DATOS INVÁLIDOS, REVISAR @Valid DEL DTO"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @PostMapping
    public ResponseEntity<VentaResponseDto> crear(@Valid @RequestBody VentaRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ventaService.guardar(dto));
    }


    // Actualizar venta
    @Operation(
            summary = "ACTUALIZAR VENTA",
            description = "Permite actualizar los datos de una venta mediante su ID"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "VENTA ACTUALIZADA CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "DATOS INVÁLIDOS, REVISAR @Valid DEL DTO"),
                    @ApiResponse(responseCode = "404", description = "VENTA NO ENCONTRADA"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<VentaResponseDto> update(@Valid @RequestBody VentaRequestDto dto, @PathVariable Long id) {
        return ResponseEntity.ok().body(ventaService.actualizar(dto, id));
    }


    // Listar todas las ventas
    @Operation(
            summary = "LISTAR TODAS LAS VENTAS",
            description = "Permite consultar todas las ventas registradas en la base de datos"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "VENTAS CONSULTADAS CORRECTAMENTE"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @GetMapping
    public ResponseEntity<List<VentaResponseDto>> listar() {
        return ResponseEntity.ok(ventaService.listar());
    }


    // Buscar venta por ID
    @Operation(
            summary = "BUSCAR VENTA POR ID",
            description = "Permite consultar una venta mediante su identificador"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "VENTA ENCONTRADA CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "ID INVÁLIDO"),
                    @ApiResponse(responseCode = "404", description = "VENTA NO ENCONTRADA"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<VentaResponseDto> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok(ventaService.buscarId(id));
    }


    // Buscar ventas por total mayor que
    @Operation(
            summary = "BUSCAR VENTAS POR TOTAL",
            description = "Permite consultar las ventas cuyo total sea mayor al valor ingresado"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "CONSULTA REALIZADA CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "VALOR INGRESADO INVÁLIDO"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @GetMapping("/total")
    public ResponseEntity<List<VentaResponseDto>> buscarTotalMayorQue(@RequestParam BigDecimal valor) {
        return ResponseEntity.ok(ventaService.filtrarTotalMayorQue(valor));
    }


    // Buscar ventas por cliente
    @Operation(
            summary = "BUSCAR VENTAS POR CLIENTE",
            description = "Permite consultar todas las ventas asociadas al ID de un cliente"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "CONSULTA REALIZADA CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "ID DEL CLIENTE INVÁLIDO"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @GetMapping("/cliente")
    public ResponseEntity<List<VentaResponseDto>> buscarPorCliente(@RequestParam Long cliente) {
        return ResponseEntity.ok(ventaService.filtrarPorCliente(cliente));
    }


    // Eliminar venta
    @Operation(
            summary = "ELIMINAR VENTA",
            description = "Permite eliminar una venta de la base de datos mediante su ID"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "204", description = "VENTA ELIMINADA CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "ID INVÁLIDO"),
                    @ApiResponse(responseCode = "404", description = "VENTA NO ENCONTRADA"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        ventaService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}