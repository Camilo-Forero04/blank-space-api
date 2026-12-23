package com.blank_space_api.repository;

import com.blank_space_api.model.Resena;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ResenaRepository extends JpaRepository<Resena, Long> {

    List<Resena> findAllByOrderByFechaCreacionDesc();
}
