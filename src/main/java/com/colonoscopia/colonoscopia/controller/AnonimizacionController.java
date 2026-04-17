package com.colonoscopia.colonoscopia.controller;

import com.colonoscopia.colonoscopia.models.Anonimizacion;
import com.colonoscopia.colonoscopia.repository.AnonimizacionRepository;
import com.colonoscopia.colonoscopia.service.AnonimizacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/anonimizaciones")
@CrossOrigin("*")
public class AnonimizacionController {

    @Autowired
    private AnonimizacionService service;

    @GetMapping
    public List<Anonimizacion> listar() {
        return service.listar();
    }

    @PostMapping
    public Anonimizacion guardar(@RequestBody Anonimizacion obj) {
        return service.guardar(obj);
    }

    @GetMapping("/{id}")
    public Anonimizacion obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}