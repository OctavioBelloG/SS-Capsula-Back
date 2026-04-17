package com.colonoscopia.colonoscopia.service;

import com.colonoscopia.colonoscopia.models.ProcesoPreprocesamiento;
import com.colonoscopia.colonoscopia.repository.ProcesoPreprocesamientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProcesoPreprocesamientoService {

    @Autowired
    private ProcesoPreprocesamientoRepository repository;

    public List<ProcesoPreprocesamiento> listar() {
        return repository.findAll();
    }

    public ProcesoPreprocesamiento guardar(ProcesoPreprocesamiento obj) {
        return repository.save(obj);
    }

    public ProcesoPreprocesamiento obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
