package com.tienda.controller;

import com.tienda.model.Boleta;
import com.tienda.service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    @PostMapping
    public ResponseEntity<?> crearVenta(@RequestBody VentaRequest request) {
        try {
            Boleta nuevaBoleta = ventaService.realizarVenta(request.email, request.items);
            return ResponseEntity.ok(nuevaBoleta);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DTO para recibir la petición completa
    public static class VentaRequest {
        public String email; // Quién compra
        public List<VentaService.ItemVentaRequest> items; // Qué compra
    }
}