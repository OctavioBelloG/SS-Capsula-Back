package com.colonoscopia.colonoscopia.controller;

import com.colonoscopia.colonoscopia.models.ModeloIA;
import com.colonoscopia.colonoscopia.repository.ModeloIARepository;
import com.colonoscopia.colonoscopia.service.ModeloIAService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/modelos")
@CrossOrigin("*")
public class ModeloIAController {

    @Autowired
    private ModeloIAService service;

    @GetMapping
    public List<ModeloIA> listar() {
        return service.listar();
    }

    @PostMapping
    public ModeloIA guardar(@RequestBody ModeloIA obj) {
        return service.guardar(obj);
    }

    @GetMapping("/{id}")
    public ModeloIA obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}