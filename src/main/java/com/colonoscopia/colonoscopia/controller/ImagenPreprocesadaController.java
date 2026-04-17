package com.colonoscopia.colonoscopia.controller;

import com.colonoscopia.colonoscopia.models.ImagenPreprocesada;
import com.colonoscopia.colonoscopia.repository.ImagenPreprocesadaRepository;
import com.colonoscopia.colonoscopia.service.ImagenPreprocesadaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/imagenes-preprocesadas")
@CrossOrigin("*")
public class ImagenPreprocesadaController {

    @Autowired
    private ImagenPreprocesadaService service;

    @GetMapping
    public List<ImagenPreprocesada> listar() {
        return service.listar();
    }

    @PostMapping
    public ImagenPreprocesada guardar(@RequestBody ImagenPreprocesada obj) {
        return service.guardar(obj);
    }

    @GetMapping("/{id}")
    public ImagenPreprocesada obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}