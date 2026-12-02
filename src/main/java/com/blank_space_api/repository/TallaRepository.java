package com.blank_space_api.repository;

import com.blank_space_api.model.Talla;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TallaRepository extends JpaRepository<Talla,Long> {
    boolean existsByNombreIgnoreCase(String nombre);

}
