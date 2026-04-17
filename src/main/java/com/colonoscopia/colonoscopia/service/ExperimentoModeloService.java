package com.colonoscopia.colonoscopia.service;

import com.colonoscopia.colonoscopia.models.ExperimentoModelo;
import com.colonoscopia.colonoscopia.repository.ExperimentoModeloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExperimentoModeloService {

    @Autowired
    private ExperimentoModeloRepository repository;

    public List<ExperimentoModelo> listar() {
        return repository.findAll();
    }

    public ExperimentoModelo guardar(ExperimentoModelo obj) {
        return repository.save(obj);
    }

    public ExperimentoModelo obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}