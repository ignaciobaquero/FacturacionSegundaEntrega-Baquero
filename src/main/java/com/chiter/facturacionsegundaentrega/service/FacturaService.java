package com.chiter.facturacionsegundaentrega.service;

import com.chiter.facturacionsegundaentrega.entity.Factura;
import java.util.List;

public interface FacturaService {
    Factura save(Factura factura);
    List<Factura> findAll();
    Factura findById(Long id);
    void deleteById(Long id);
}
