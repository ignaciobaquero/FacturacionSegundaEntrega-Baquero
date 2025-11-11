package com.chiter.facturacionsegundaentrega.repository;

import com.chiter.facturacionsegundaentrega.entity.DetalleFactura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetalleFacturaRepository extends JpaRepository<DetalleFactura, Long> {
}
