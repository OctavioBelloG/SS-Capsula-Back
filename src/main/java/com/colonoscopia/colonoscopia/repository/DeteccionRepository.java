package com.colonoscopia.colonoscopia.repository;

import com.colonoscopia.colonoscopia.models.Deteccion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeteccionRepository extends JpaRepository<Deteccion, Integer> {
}