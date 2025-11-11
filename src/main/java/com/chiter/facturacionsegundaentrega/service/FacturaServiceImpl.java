package com.chiter.facturacionsegundaentrega.service;

import com.chiter.facturacionsegundaentrega.entity.Factura;
import com.chiter.facturacionsegundaentrega.repository.FacturaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FacturaServiceImpl implements FacturaService {

    private final FacturaRepository repo;

    public FacturaServiceImpl(FacturaRepository repo) {
        this.repo = repo;
    }

    @Override
    public Factura save(Factura factura) {
        // total calculation (simple)
        if (factura.getDetalles() != null) {
            double total = factura.getDetalles().stream().mapToDouble(d -> d.getSubtotal()).sum();
            factura.setTotal(total);
            factura.getDetalles().forEach(d -> d.setFactura(factura));
        }
        return repo.save(factura);
    }

    @Override
    public List<Factura> findAll() {
        return repo.findAll();
    }

    @Override
    public Factura findById(Long id) {
        Optional<Factura> opt = repo.findById(id);
        return opt.orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
