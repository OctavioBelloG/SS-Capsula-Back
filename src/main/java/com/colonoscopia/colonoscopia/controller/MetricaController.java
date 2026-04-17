package com.colonoscopia.colonoscopia.controller;

import com.colonoscopia.colonoscopia.models.Metrica;
import com.colonoscopia.colonoscopia.repository.MetricaRepository;
import com.colonoscopia.colonoscopia.service.MetricaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/metricas")
@CrossOrigin("*")
public class MetricaController {

    @Autowired
    private MetricaService service;

    @GetMapping
    public List<Metrica> listar() {
        return service.listar();
    }

    @PostMapping
    public Metrica guardar(@RequestBody Metrica obj) {
        return service.guardar(obj);
    }

    @GetMapping("/{id}")
    public Metrica obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}