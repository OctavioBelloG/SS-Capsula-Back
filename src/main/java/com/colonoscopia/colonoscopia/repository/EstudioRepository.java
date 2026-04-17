package com.colonoscopia.colonoscopia.repository;


import com.colonoscopia.colonoscopia.models.Estudio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudioRepository extends JpaRepository<Estudio, Integer> {
}
