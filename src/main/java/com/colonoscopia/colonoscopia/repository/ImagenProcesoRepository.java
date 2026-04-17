package com.colonoscopia.colonoscopia.repository;

import com.colonoscopia.colonoscopia.models.ImagenProceso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImagenProcesoRepository extends JpaRepository<ImagenProceso, Integer> {
}