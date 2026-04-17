package com.colonoscopia.colonoscopia.service;

import com.colonoscopia.colonoscopia.models.EtiquetaManual;
import com.colonoscopia.colonoscopia.repository.EtiquetaManualRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtiquetaManualService {

    @Autowired
    private EtiquetaManualRepository repository;

    public List<EtiquetaManual> listar() {
        return repository.findAll();
    }

    public EtiquetaManual guardar(EtiquetaManual obj) {
        return repository.save(obj);
    }

    public EtiquetaManual obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
