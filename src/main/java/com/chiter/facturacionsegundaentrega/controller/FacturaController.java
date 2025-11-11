package com.chiter.facturacionsegundaentrega.controller;

import com.chiter.facturacionsegundaentrega.entity.Factura;
import com.chiter.facturacionsegundaentrega.service.FacturaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facturas")
public class FacturaController {

    private final FacturaService service;

    public FacturaController(FacturaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Factura> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Factura> get(@PathVariable Long id) {
        Factura f = service.findById(id);
        if (f == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(f);
    }

    @PostMapping
    public ResponseEntity<Factura> create(@RequestBody Factura factura) {
        Factura saved = service.save(factura);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
