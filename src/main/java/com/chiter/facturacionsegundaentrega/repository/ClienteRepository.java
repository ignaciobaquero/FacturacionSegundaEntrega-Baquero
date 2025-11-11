package com.chiter.facturacionsegundaentrega.repository;

import com.chiter.facturacionsegundaentrega.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
