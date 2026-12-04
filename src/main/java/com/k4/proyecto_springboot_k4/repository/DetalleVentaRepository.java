package com.k4.proyecto_springboot_k4.repository;

import com.k4.proyecto_springboot_k4.model.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {

    boolean existsByProductoId(Long productoId);

    boolean existsByVentaId(Long ventaId);
}
