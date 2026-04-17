package com.colonoscopia.colonoscopia.repository;

import com.colonoscopia.colonoscopia.models.Video;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoRepository extends JpaRepository<Video, Integer> {
}