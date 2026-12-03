package com.example.demo.Controller;

import com.example.demo.DTOs.CompraRequest;
import com.example.demo.Entity.Compra;
import com.example.demo.Service.CompraService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compras")
@Tag(name = "Compras", description = "API para la gestión de compras")
public class CompraController {

    private final CompraService compraService;

    @Autowired
    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @PostMapping
    public ResponseEntity<?> crearCompra(@RequestBody CompraRequest request) {
        Compra nuevaCompra = compraService.registrarCompra(request);
        if (nuevaCompra == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Usuario o Producto no encontrado");
        }
        return new ResponseEntity<>(nuevaCompra, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Compra>> getAllCompras() {
        return ResponseEntity.ok(compraService.findAll());
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Compra>> getComprasPorUsuario(@PathVariable Integer usuarioId) {
        return ResponseEntity.ok(compraService.findByUsuarioId(usuarioId));
    }
}