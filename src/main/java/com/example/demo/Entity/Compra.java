package com.example.demo.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Compras")
public class Compra {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;

        //Relación de las tablas Compras y usuarios: Muchas compras pueden tener un solo usuario
        @ManyToOne
        @JoinColumn(name="usuario_id", nullable = false)
        private Usuario usuario;

        // Relación: Muchas compras pueden ser de un mismo Producto
        @ManyToOne
        @JoinColumn(name = "producto_id", nullable = false)
        private Producto producto;

        @Column(nullable = false)
        private Integer cantidad;

        @Column(nullable = false)
        private Double total;

        @Column(nullable = false)
        private LocalDateTime fechaCompra;


        // Constructor por defecto obligatorio para JPA y Jackson
        public Compra() {
        }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public LocalDateTime getFechaCompra() { return fechaCompra; }
    public void setFechaCompra(LocalDateTime fechaCompra) { this.fechaCompra = fechaCompra; }
}


