package com.chiter.facturacionsegundaentrega.service;

import com.chiter.facturacionsegundaentrega.entity.Producto;
import com.chiter.facturacionsegundaentrega.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repo;

    public ProductoServiceImpl(ProductoRepository repo) {
        this.repo = repo;
    }

    @Override
    public Producto save(Producto producto) {
        return repo.save(producto);
    }

    @Override
    public List<Producto> findAll() {
        return repo.findAll();
    }

    @Override
    public Producto findById(Long id) {
        Optional<Producto> opt = repo.findById(id);
        return opt.orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
