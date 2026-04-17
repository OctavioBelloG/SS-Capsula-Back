package com.colonoscopia.colonoscopia.controller;

import com.colonoscopia.colonoscopia.models.Paciente;
import com.colonoscopia.colonoscopia.repository.PacienteRepository;
import com.colonoscopia.colonoscopia.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
@CrossOrigin("*")
public class PacienteController {

    @Autowired
    private PacienteService service;

    @GetMapping
    public List<Paciente> listar() {
        return service.listar();
    }

    @PostMapping
    public Paciente guardar(@RequestBody Paciente obj) {
        return service.guardar(obj);
    }

    @GetMapping("/{id}")
    public Paciente obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}