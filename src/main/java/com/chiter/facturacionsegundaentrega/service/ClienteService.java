package com.chiter.facturacionsegundaentrega.service;

import com.chiter.facturacionsegundaentrega.entity.Cliente;
import java.util.List;

public interface ClienteService {
    Cliente save(Cliente cliente);
    List<Cliente> findAll();
    Cliente findById(Long id);
    void deleteById(Long id);
}
