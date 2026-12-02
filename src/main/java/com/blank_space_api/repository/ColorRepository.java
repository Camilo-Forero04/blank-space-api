package com.blank_space_api.repository;

import com.blank_space_api.model.Color;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ColorRepository extends JpaRepository<Color, Long> {
    boolean existsByNombreIgnoreCase(String nombre);
}
