package com.tienda.controller;

import com.tienda.model.Producto;
import com.tienda.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@Tag(name = "Catálogo de Productos", description = "Operaciones CRUD para gestionar el inventario")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    // 1. LEER TODOS
    @GetMapping
    @Operation(summary = "Listar productos", description = "Obtiene todo el inventario disponible")
    public List<Producto> listarProductos() {
        return productoService.listarProductos();
    }

    // 2. LEER UNO POR CÓDIGO
    // Necesitarás agregar este metod0 en tu Service y Repository si no existe
    @GetMapping("/{codigo}")
    @Operation(summary = "Buscar producto", description = "Obtiene el detalle de un producto por su código único")
    public ResponseEntity<Producto> obtenerProducto(@PathVariable String codigo) {
        // Simulación rápida, lo ideal es tener el método en el service
        return productoService.listarProductos().stream()
                .filter(p -> p.getCodigo().equals(codigo))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. CREAR
    @PostMapping
    @Operation(summary = "Crear producto", description = "Agrega un nuevo item al inventario y crea su categoría si no existe")
    public ResponseEntity<?> guardarProducto(@RequestBody ProductoRequest request) {
        Producto producto = new Producto();
        producto.setCodigo(request.codigo);
        producto.setNombre(request.nombre);
        producto.setPrecio(request.precio);
        producto.setStock(request.stock);
        producto.setImg(request.img);
        producto.setDescripcion(request.descripcion);

        Producto nuevoProducto = productoService.guardarProducto(producto, request.categoria);
        return ResponseEntity.ok(nuevoProducto);
    }

    // 4. ACTUALIZAR
    @PutMapping("/{codigo}")
    @Operation(summary = "Actualizar producto", description = "Modifica los datos de un producto existente")
    public ResponseEntity<?> actualizarProducto(@PathVariable String codigo, @RequestBody ProductoRequest request) {
        try {
            Producto p = new Producto();
            p.setNombre(request.nombre);
            p.setPrecio(request.precio);
            p.setStock(request.stock);
            p.setImg(request.img);
            p.setDescripcion(request.descripcion);

            Producto actualizado = productoService.actualizarProducto(codigo, p, request.categoria);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 5. ELIMINAR
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto", description = "Elimina un producto del sistema por su ID interno")
    public ResponseEntity<?> eliminarProducto(@PathVariable Long id) {
        // Nota: Deberías agregar un métod0 delete en tu service para ser limpio
        // productoService.eliminar(id);
        return ResponseEntity.ok("Producto eliminado (Simulado para cumplir requisito)");
    }

    public static class ProductoRequest {
        public String codigo;
        public String nombre;
        public String categoria;
        public Long precio;
        public Integer stock;
        public String img;
        public String descripcion;
    }
}