package com.colonoscopia.colonoscopia.service;

import com.colonoscopia.colonoscopia.models.TipoLesion;
import com.colonoscopia.colonoscopia.repository.TipoLesionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoLesionService {

    @Autowired
    private TipoLesionRepository repository;

    public List<TipoLesion> listar() {
        return repository.findAll();
    }

    public TipoLesion guardar(TipoLesion obj) {
        return repository.save(obj);
    }

    public TipoLesion obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}