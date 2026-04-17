package com.colonoscopia.colonoscopia.controller;

import com.colonoscopia.colonoscopia.models.ImagenProceso;
import com.colonoscopia.colonoscopia.repository.ImagenProcesoRepository;
import com.colonoscopia.colonoscopia.service.ImagenProcesoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/imagen-proceso")
@CrossOrigin("*")
public class ImagenProcesoController {

    @Autowired
    private ImagenProcesoService service;

    @GetMapping
    public List<ImagenProceso> listar() {
        return service.listar();
    }

    @PostMapping
    public ImagenProceso guardar(@RequestBody ImagenProceso obj) {
        return service.guardar(obj);
    }

    @GetMapping("/{id}")
    public ImagenProceso obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
