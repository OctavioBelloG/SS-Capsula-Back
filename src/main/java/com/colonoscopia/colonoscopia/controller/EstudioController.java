package com.colonoscopia.colonoscopia.controller;

import com.colonoscopia.colonoscopia.models.Estudio;
import com.colonoscopia.colonoscopia.repository.EstudioRepository;
import com.colonoscopia.colonoscopia.service.EstudioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudios")
@CrossOrigin("*")
public class EstudioController {

    @Autowired
    private EstudioService service;

    @GetMapping
    public List<Estudio> listar() {
        return service.listar();
    }

    @PostMapping
    public Estudio guardar(@RequestBody Estudio obj) {
        return service.guardar(obj);
    }

    @GetMapping("/{id}")
    public Estudio obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}