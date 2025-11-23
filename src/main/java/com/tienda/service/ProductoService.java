package com.tienda.service;

import com.tienda.model.Categoria;
import com.tienda.model.Producto;
import com.tienda.repository.CategoriaRepository;
import com.tienda.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    @Transactional
    public Producto guardarProducto(Producto producto, String nombreCategoria) {
        // 1. Validación: Verificar si el código ya existe
        if (producto.getId() == null && productoRepository.existsByCodigo(producto.getCodigo())) {
            throw new RuntimeException("El código " + producto.getCodigo() + " ya existe.");
        }

        // 2. Manejo de Categoría
        // Buscamos si la categoría existe por nombre
        // Si no existe, la creamos automáticamente
        Categoria categoria = categoriaRepository.findByNombre(nombreCategoria)
                .orElseGet(() -> {
                    Categoria nueva = new Categoria();
                    nueva.setNombre(nombreCategoria);
                    return categoriaRepository.save(nueva);
                });

        producto.setCategoria(categoria);

        return productoRepository.save(producto);
    }

    // Métod0 para actualizar
    public Producto actualizarProducto(String codigo, Producto productoActualizado, String nombreCategoria) {
        Producto productoExistente = productoRepository.findByCodigo(codigo)
                .orElseThrow(() -> new RuntimeException("Producto con código " + codigo + " no encontrado."));

        // Actualizamos campos
        productoExistente.setNombre(productoActualizado.getNombre());
        productoExistente.setPrecio(productoActualizado.getPrecio());
        productoExistente.setStock(productoActualizado.getStock());
        productoExistente.setImg(productoActualizado.getImg());
        productoExistente.setDescripcion(productoActualizado.getDescripcion());

        // Actualizamos categoría si cambió
        if (nombreCategoria != null) {
            Categoria categoria = categoriaRepository.findByNombre(nombreCategoria)
                    .orElseGet(() -> {
                        Categoria nueva = new Categoria();
                        nueva.setNombre(nombreCategoria);
                        return categoriaRepository.save(nueva);
                    });
            productoExistente.setCategoria(categoria);
        }

        return productoRepository.save(productoExistente);
    }
}