package com.colonoscopia.colonoscopia.service;

import com.colonoscopia.colonoscopia.models.Metrica;
import com.colonoscopia.colonoscopia.repository.MetricaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MetricaService {

    @Autowired
    private MetricaRepository repository;

    public List<Metrica> listar() {
        return repository.findAll();
    }

    public Metrica guardar(Metrica obj) {
        return repository.save(obj);
    }

    public Metrica obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
