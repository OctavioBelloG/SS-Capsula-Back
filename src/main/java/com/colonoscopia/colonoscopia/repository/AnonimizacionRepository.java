package com.colonoscopia.colonoscopia.repository;

import com.colonoscopia.colonoscopia.models.Anonimizacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnonimizacionRepository extends JpaRepository<Anonimizacion, Integer> {
}