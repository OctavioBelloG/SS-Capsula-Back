package com.colonoscopia.colonoscopia.service;

import com.colonoscopia.colonoscopia.models.ImagenOriginal;
import com.colonoscopia.colonoscopia.repository.ImagenOriginalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImagenOriginalService {

    @Autowired
    private ImagenOriginalRepository repository;

    public List<ImagenOriginal> listar() {
        return repository.findAll();
    }

    public ImagenOriginal guardar(ImagenOriginal obj) {
        return repository.save(obj);
    }

    public ImagenOriginal obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}