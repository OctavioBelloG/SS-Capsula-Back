package com.colonoscopia.colonoscopia.controller;

import com.colonoscopia.colonoscopia.models.EtiquetaManual;
import com.colonoscopia.colonoscopia.repository.EtiquetaManualRepository;
import com.colonoscopia.colonoscopia.service.EtiquetaManualService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etiquetas")
@CrossOrigin("*")
public class EtiquetaManualController {

    @Autowired
    private EtiquetaManualService service;

    @GetMapping
    public List<EtiquetaManual> listar() {
        return service.listar();
    }

    @PostMapping
    public EtiquetaManual guardar(@RequestBody EtiquetaManual obj) {
        return service.guardar(obj);
    }

    @GetMapping("/{id}")
    public EtiquetaManual obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
