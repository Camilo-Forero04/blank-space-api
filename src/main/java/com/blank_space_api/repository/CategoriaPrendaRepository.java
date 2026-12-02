package com.blank_space_api.repository;

import com.blank_space_api.model.CategoriaPrenda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaPrendaRepository extends JpaRepository<CategoriaPrenda, Integer> {
    boolean existsByNombreIgnoreCase(String nombre);
}