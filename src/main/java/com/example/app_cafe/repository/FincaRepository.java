package com.example.app_cafe.repository;

import com.example.app_cafe.model.Finca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FincaRepository extends JpaRepository<Finca, Long> {
    
}
