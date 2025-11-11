package com.chiter.facturacionsegundaentrega.repository;

import com.chiter.facturacionsegundaentrega.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
