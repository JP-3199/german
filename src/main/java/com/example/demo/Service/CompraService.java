package com.example.demo.Service;

import com.example.demo.DTOs.CompraRequest;
import com.example.demo.Entity.Compra;
import com.example.demo.Entity.Producto;
import com.example.demo.Entity.Usuario;
import com.example.demo.Repository.CompraRepository;
import com.example.demo.Repository.ProductoRepository;
import com.example.demo.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CompraService {

    private final CompraRepository compraRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;

    @Autowired
    public CompraService(CompraRepository compraRepository,
                         UsuarioRepository usuarioRepository,
                         ProductoRepository productoRepository) {
        this.compraRepository = compraRepository;
        this.usuarioRepository = usuarioRepository;
        this.productoRepository = productoRepository;
    }

    public Compra registrarCompra(CompraRequest request) {
        // 1. Buscamos que tanto el usuario como el producto existan en la BD
        Usuario usuario = usuarioRepository.findById(request.getUsuarioId()).orElse(null);
        Producto producto = productoRepository.findById(request.getProductoId()).orElse(null);

        if (usuario == null || producto == null) {
            return null;
        }

        // 2. Armamos la compra calculando el total y la fecha en el servidor
        Compra compra = new Compra();
        compra.setUsuario(usuario);
        compra.setProducto(producto);
        compra.setCantidad(request.getCantidad());
        compra.setTotal((double) (producto.getPrecio() * request.getCantidad()));
        compra.setFechaCompra(LocalDateTime.now());

        return compraRepository.save(compra);
    }

    public List<Compra> findAll() {
        return compraRepository.findAll();
    }

    public List<Compra> findByUsuarioId(Integer usuarioId) {
        return compraRepository.findByUsuarioId(usuarioId);
    }
}