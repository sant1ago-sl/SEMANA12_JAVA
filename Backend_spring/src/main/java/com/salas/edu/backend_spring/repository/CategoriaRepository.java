package com.salas.edu.backend_spring.repository;

import com.salas.edu.backend_spring.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}