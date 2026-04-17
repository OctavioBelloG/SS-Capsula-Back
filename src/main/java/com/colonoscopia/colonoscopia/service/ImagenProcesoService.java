package com.colonoscopia.colonoscopia.service;

import com.colonoscopia.colonoscopia.models.ImagenProceso;
import com.colonoscopia.colonoscopia.repository.ImagenProcesoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImagenProcesoService {

    @Autowired
    private ImagenProcesoRepository repository;

    public List<ImagenProceso> listar() {
        return repository.findAll();
    }

    public ImagenProceso guardar(ImagenProceso obj) {
        return repository.save(obj);
    }

    public ImagenProceso obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}