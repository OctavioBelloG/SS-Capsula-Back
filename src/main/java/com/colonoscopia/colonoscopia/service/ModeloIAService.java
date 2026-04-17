package com.colonoscopia.colonoscopia.service;

import com.colonoscopia.colonoscopia.models.ModeloIA;
import com.colonoscopia.colonoscopia.repository.ModeloIARepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModeloIAService {

    @Autowired
    private ModeloIARepository repository;

    public List<ModeloIA> listar() {
        return repository.findAll();
    }

    public ModeloIA guardar(ModeloIA obj) {
        return repository.save(obj);
    }

    public ModeloIA obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}