package com.colonoscopia.colonoscopia.controller;

import com.colonoscopia.colonoscopia.models.TipoLesion;
import com.colonoscopia.colonoscopia.repository.TipoLesionRepository;
import com.colonoscopia.colonoscopia.service.TipoLesionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tipos-lesion")
@CrossOrigin("*")
public class TipoLesionController {

    @Autowired
    private TipoLesionService service;

    @GetMapping
    public List<TipoLesion> listar() {
        return service.listar();
    }

    @PostMapping
    public TipoLesion guardar(@RequestBody TipoLesion obj) {
        return service.guardar(obj);
    }

    @GetMapping("/{id}")
    public TipoLesion obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
