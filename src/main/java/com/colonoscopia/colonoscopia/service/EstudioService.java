package com.colonoscopia.colonoscopia.service;

import com.colonoscopia.colonoscopia.models.Estudio;
import com.colonoscopia.colonoscopia.repository.EstudioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudioService {

    @Autowired
    private EstudioRepository repository;

    public List<Estudio> listar() {
        return repository.findAll();
    }

    public Estudio guardar(Estudio obj) {
        return repository.save(obj);
    }

    public Estudio obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}