package com.colonoscopia.colonoscopia.controller;

import com.colonoscopia.colonoscopia.models.Video;
import com.colonoscopia.colonoscopia.repository.VideoRepository;
import com.colonoscopia.colonoscopia.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/videos")
@CrossOrigin("*")
public class VideoController {

    @Autowired
    private VideoService service;

    @GetMapping
    public List<Video> listar() {
        return service.listar();
    }

    @PostMapping
    public Video guardar(@RequestBody Video obj) {
        return service.guardar(obj);
    }

    @GetMapping("/{id}")
    public Video obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
