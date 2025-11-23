package com.tienda.service;

import com.tienda.model.*;
import com.tienda.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VentaService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private BoletaRepository boletaRepository;

    @Transactional // Si falla algo (ej: sin stock), se cancela tod0
    public Boleta realizarVenta(String emailUsuario, List<ItemVentaRequest> items) {

        // 1. Buscar Usuario
        Usuario usuario = usuarioRepository.findByEmail(emailUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // 2. Crear Cabecera de Boleta
        Boleta boleta = new Boleta();
        boleta.setFecha(LocalDateTime.now());
        boleta.setUsuario(usuario);

        long totalCalculado = 0;

        // 3. Procesar cada item del carrito
        for (ItemVentaRequest item : items) {
            Producto producto = productoRepository.findByCodigo(item.codigo)
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + item.codigo));

            // A. Validar Stock
            if (producto.getStock() < item.cantidad) {
                throw new RuntimeException("Stock insuficiente para: " + producto.getNombre());
            }

            // B. Descontar Stock
            producto.setStock(producto.getStock() - item.cantidad);
            productoRepository.save(producto);

            // C. Crear Detalle y congelar precio
            DetalleBoleta detalle = new DetalleBoleta();
            detalle.setBoleta(boleta);
            detalle.setProducto(producto);
            detalle.setCantidad(item.cantidad);
            detalle.setPrecioUnitario(producto.getPrecio()); // Usamos precio de la BD, no del JSON

            boleta.getDetalles().add(detalle);

            // D. Sumar al total
            totalCalculado += (producto.getPrecio() * item.cantidad);
        }

        boleta.setTotal(totalCalculado);

        // 4. Guardar tod0 (Boleta + Detalles) en un solo paso
        return boletaRepository.save(boleta);
    }

    // Clase auxiliar (DTO) para recibir datos del carrito
    public static class ItemVentaRequest {
        public String codigo;   // Código del producto (ej: JDM001)
        public Integer cantidad;
    }
}