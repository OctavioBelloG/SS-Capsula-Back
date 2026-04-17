package com.colonoscopia.colonoscopia.controller;

import com.colonoscopia.colonoscopia.models.ImagenOriginal;
import com.colonoscopia.colonoscopia.repository.ImagenOriginalRepository;
import com.colonoscopia.colonoscopia.service.ImagenOriginalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/imagenes-originales")
@CrossOrigin("*")
public class ImagenOriginalController {

    @Autowired
    private ImagenOriginalService service;

    @GetMapping
    public List<ImagenOriginal> listar() {
        return service.listar();
    }

    @PostMapping
    public ImagenOriginal guardar(@RequestBody ImagenOriginal obj) {
        return service.guardar(obj);
    }

    @GetMapping("/{id}")
    public ImagenOriginal obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}