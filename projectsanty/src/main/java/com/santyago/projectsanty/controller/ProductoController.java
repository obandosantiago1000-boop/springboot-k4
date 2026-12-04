package com.santyago.projectsanty.controller;

import com.santyago.projectsanty.dto.request.ActualizarNombreProductoRequestDto;
import com.santyago.projectsanty.dto.request.ProductoRequestDto;
import com.santyago.projectsanty.dto.response.ProductoResponseDto;
import com.santyago.projectsanty.service.ProductoService;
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

@Tag(name = "PRODUCTO", description = "GESTIÓN DE PRODUCTOS")
@RestController
@RequestMapping("/api/producto")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    // Crear producto
    @Operation(
            summary = "CREAR NUEVO PRODUCTO",
            description = "Requiere nombre, marca, precio compra, precio venta y stock"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "201", description = "PRODUCTO CREADO CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "DATOS INVÁLIDOS, REVISAR @Valid DEL DTO"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @PostMapping
    public ResponseEntity<ProductoResponseDto> crear(@Valid @RequestBody ProductoRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.guardar(dto));
    }


    // Actualizar producto
    @Operation(
            summary = "ACTUALIZAR PRODUCTO",
            description = "Permite actualizar todos los datos de un producto mediante su ID"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "PRODUCTO ACTUALIZADO CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "DATOS INVÁLIDOS, REVISAR @Valid DEL DTO"),
                    @ApiResponse(responseCode = "404", description = "PRODUCTO NO ENCONTRADO"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> update(@Valid @RequestBody ProductoRequestDto dto, @PathVariable Long id) {
        return ResponseEntity.ok().body(productoService.actualizar(dto, id));
    }


    // Listar todos los productos
    @Operation(
            summary = "LISTAR TODOS LOS PRODUCTOS",
            description = "Permite consultar todos los productos registrados en la base de datos"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "PRODUCTOS CONSULTADOS CORRECTAMENTE"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @GetMapping
    public ResponseEntity<List<ProductoResponseDto>> listar() {
        return ResponseEntity.ok(productoService.listar());
    }


    // Buscar producto por ID
    @Operation(
            summary = "BUSCAR PRODUCTO POR ID",
            description = "Permite consultar un producto mediante su identificador"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "PRODUCTO ENCONTRADO CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "ID INVÁLIDO"),
                    @ApiResponse(responseCode = "404", description = "PRODUCTO NO ENCONTRADO"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.buscarId(id));
    }


    // Buscar productos por precio de compra
    @Operation(
            summary = "BUSCAR PRODUCTOS POR PRECIO DE COMPRA",
            description = "Permite consultar los productos cuyo precio de compra sea mayor al valor ingresado"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "CONSULTA REALIZADA CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "PRECIO INGRESADO INVÁLIDO"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @GetMapping("/precioCompra")
    public ResponseEntity<List<ProductoResponseDto>> buscarPrecioCompraMayorQue(@RequestParam BigDecimal precio) {
        return ResponseEntity.ok(productoService.filtrarprecioCompraMayorQue(precio));
    }


    // Buscar productos por nombre
    @Operation(
            summary = "BUSCAR PRODUCTOS POR NOMBRE",
            description = "Permite consultar los productos según el nombre ingresado"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "CONSULTA REALIZADA CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "PARÁMETRO DE NOMBRE INVÁLIDO O AUSENTE"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @GetMapping("/nombre")
    public ResponseEntity<List<ProductoResponseDto>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(productoService.filtrarPorNombre(nombre));
    }


    // Eliminar producto
    @Operation(
            summary = "ELIMINAR PRODUCTO",
            description = "Permite eliminar un producto de la base de datos mediante su ID"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "204", description = "PRODUCTO ELIMINADO CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "ID INVÁLIDO"),
                    @ApiResponse(responseCode = "404", description = "PRODUCTO NO ENCONTRADO"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    // Actualizar nombre del producto
    @Operation(
            summary = "ACTUALIZAR NOMBRE DEL PRODUCTO",
            description = "Permite modificar únicamente el nombre de un producto mediante su ID"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "NOMBRE ACTUALIZADO CORRECTAMENTE"),
                    @ApiResponse(responseCode = "400", description = "DATOS INVÁLIDOS, REVISAR @Valid DEL DTO"),
                    @ApiResponse(responseCode = "404", description = "PRODUCTO NO ENCONTRADO"),
                    @ApiResponse(responseCode = "500", description = "ERROR INTERNO DEL SERVIDOR")
            }
    )
    @PatchMapping("/{id}/nombre")
    public ResponseEntity<ProductoResponseDto> actualizarNombre(
            @PathVariable long id, @Valid @RequestBody ActualizarNombreProductoRequestDto dto
    ) {
        return ResponseEntity.ok(productoService.actualizarNombre(id, dto.nombre()));
    }
}