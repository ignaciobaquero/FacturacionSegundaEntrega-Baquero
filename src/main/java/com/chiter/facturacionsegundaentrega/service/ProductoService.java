package com.chiter.facturacionsegundaentrega.service;

import com.chiter.facturacionsegundaentrega.entity.Producto;
import java.util.List;

public interface ProductoService {
    Producto save(Producto producto);
    List<Producto> findAll();
    Producto findById(Long id);
    void deleteById(Long id);
}
