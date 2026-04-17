package com.colonoscopia.colonoscopia.service;

import com.colonoscopia.colonoscopia.models.Paciente;
import com.colonoscopia.colonoscopia.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository repository;

    public List<Paciente> listar() {
        return repository.findAll();
    }

    public Paciente guardar(Paciente obj) {
        return repository.save(obj);
    }

    public Paciente obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}