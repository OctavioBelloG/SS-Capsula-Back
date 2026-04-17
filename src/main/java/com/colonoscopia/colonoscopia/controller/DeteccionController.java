package com.colonoscopia.colonoscopia.controller;

import com.colonoscopia.colonoscopia.models.Deteccion;
import com.colonoscopia.colonoscopia.repository.DeteccionRepository;
import com.colonoscopia.colonoscopia.service.DeteccionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/detecciones")
@CrossOrigin("*")
public class DeteccionController {

    @Autowired
    private DeteccionService service;

    @GetMapping
    public List<Deteccion> listar() {
        return service.listar();
    }

    @PostMapping
    public Deteccion guardar(@RequestBody Deteccion obj) {
        return service.guardar(obj);
    }

    @GetMapping("/{id}")
    public Deteccion obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
