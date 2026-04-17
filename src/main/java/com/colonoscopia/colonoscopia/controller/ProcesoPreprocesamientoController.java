package com.colonoscopia.colonoscopia.controller;

import com.colonoscopia.colonoscopia.models.ProcesoPreprocesamiento;
import com.colonoscopia.colonoscopia.repository.ProcesoPreprocesamientoRepository;
import com.colonoscopia.colonoscopia.service.ProcesoPreprocesamientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/procesos")
@CrossOrigin("*")
public class ProcesoPreprocesamientoController {

    @Autowired
    private ProcesoPreprocesamientoService service;

    @GetMapping
    public List<ProcesoPreprocesamiento> listar() {
        return service.listar();
    }

    @PostMapping
    public ProcesoPreprocesamiento guardar(@RequestBody ProcesoPreprocesamiento obj) {
        return service.guardar(obj);
    }

    @GetMapping("/{id}")
    public ProcesoPreprocesamiento obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}