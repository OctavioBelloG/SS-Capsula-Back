package com.colonoscopia.colonoscopia.service;

import com.colonoscopia.colonoscopia.models.Deteccion;
import com.colonoscopia.colonoscopia.repository.DeteccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeteccionService {

    @Autowired
    private DeteccionRepository repository;

    public List<Deteccion> listar() {
        return repository.findAll();
    }

    public Deteccion guardar(Deteccion obj) {
        return repository.save(obj);
    }

    public Deteccion obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
