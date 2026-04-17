package com.colonoscopia.colonoscopia.service;

import com.colonoscopia.colonoscopia.models.ImagenPreprocesada;
import com.colonoscopia.colonoscopia.repository.ImagenPreprocesadaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImagenPreprocesadaService {

    @Autowired
    private ImagenPreprocesadaRepository repository;

    public List<ImagenPreprocesada> listar() {
        return repository.findAll();
    }

    public ImagenPreprocesada guardar(ImagenPreprocesada obj) {
        return repository.save(obj);
    }

    public ImagenPreprocesada obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}