package com.k4.proyecto_springboot_k4.repository;

import com.k4.proyecto_springboot_k4.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {

}

