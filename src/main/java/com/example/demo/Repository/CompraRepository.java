package com.example.demo.Repository;

import com.example.demo.Entity.Compra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CompraRepository extends JpaRepository<Compra, Integer> {
    // Permite consultar todas las compras realizadas por un usuario específico
    List<Compra> findByUsuarioId(Integer usuarioId);
}