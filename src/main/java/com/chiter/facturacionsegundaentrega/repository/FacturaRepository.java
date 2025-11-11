package com.chiter.facturacionsegundaentrega.repository;

import com.chiter.facturacionsegundaentrega.entity.Factura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacturaRepository extends JpaRepository<Factura, Long> {
}
