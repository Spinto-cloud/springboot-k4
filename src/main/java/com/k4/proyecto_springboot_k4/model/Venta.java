
package com.k4.proyecto_springboot_k4.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "ventas")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal total;

    private Long cliente;

    private BigDecimal vueltos;

    public Venta() {
    }

    public Venta(BigDecimal total, Long cliente, BigDecimal vueltos) {
        this.total = total;
        this.cliente = cliente;
        this.vueltos = vueltos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public Long getCliente() {
        return cliente;
    }

    public void setCliente(Long cliente) {
        this.cliente = cliente;
    }

    public BigDecimal getVueltos() {
        return vueltos;
    }

    public void setVueltos(BigDecimal vueltos) {
        this.vueltos = vueltos;
    }
}
