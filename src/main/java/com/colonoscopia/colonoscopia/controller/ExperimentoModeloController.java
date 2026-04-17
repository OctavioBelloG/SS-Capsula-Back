package com.colonoscopia.colonoscopia.controller;

import com.colonoscopia.colonoscopia.models.ExperimentoModelo;
import com.colonoscopia.colonoscopia.repository.ExperimentoModeloRepository;
import com.colonoscopia.colonoscopia.service.ExperimentoModeloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/experimentos")
@CrossOrigin("*")
public class ExperimentoModeloController {

    @Autowired
    private ExperimentoModeloService service;

    @GetMapping
    public List<ExperimentoModelo> listar() {
        return service.listar();
    }

    @PostMapping
    public ExperimentoModelo guardar(@RequestBody ExperimentoModelo obj) {
        return service.guardar(obj);
    }

    @GetMapping("/{id}")
    public ExperimentoModelo obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}