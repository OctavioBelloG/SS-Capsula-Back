package com.colonoscopia.colonoscopia.service;

import com.colonoscopia.colonoscopia.models.Video;
import com.colonoscopia.colonoscopia.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideoService {

    @Autowired
    private VideoRepository repository;

    public List<Video> listar() {
        return repository.findAll();
    }

    public Video guardar(Video obj) {
        return repository.save(obj);
    }

    public Video obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}