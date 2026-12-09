package com.blank_space_api.repository;

import com.blank_space_api.model.Disenio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DisenioRepository extends JpaRepository<Disenio, Long> {

    Optional<Disenio> findByIdAndUsuario_Correo(Long id, String correo);

    List<Disenio> findByUsuario_CorreoOrderByIdDesc(String correo);
}