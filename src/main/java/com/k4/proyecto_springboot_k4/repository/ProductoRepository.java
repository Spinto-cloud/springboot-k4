package com.k4.proyecto_springboot_k4.repository;

import com.k4.proyecto_springboot_k4.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByPrecioCompraGreaterThan(BigDecimal precio);

    List<Producto> findByNombreAndPrecioVentaGreaterThanAndMarcaIgnoreCase(
            String nombre, BigDecimal precioVenta, String marca);
}

