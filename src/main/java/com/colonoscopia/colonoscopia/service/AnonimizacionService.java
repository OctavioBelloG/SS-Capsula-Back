package com.colonoscopia.colonoscopia.service;

import com.colonoscopia.colonoscopia.models.Anonimizacion;
import com.colonoscopia.colonoscopia.repository.AnonimizacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnonimizacionService {

    @Autowired
    private AnonimizacionRepository repository;

    public List<Anonimizacion> listar() {
        return repository.findAll();
    }

    public Anonimizacion guardar(Anonimizacion obj) {
        return repository.save(obj);
    }

    public Anonimizacion obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
