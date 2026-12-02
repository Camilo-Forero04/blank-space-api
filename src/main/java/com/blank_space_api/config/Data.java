package com.blank_space_api.config;

import com.blank_space_api.model.Rol;
import com.blank_space_api.repository.RolRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Data implements CommandLineRunner {

    private final RolRepository rolRepository;

    public Data(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    public void run(String... args) {
        crearSiNoExiste("ADMIN");
        crearSiNoExiste("CLIENTE");
    }

    private void crearSiNoExiste(String nombre) {
        if (rolRepository.findByNombreIgnoreCase(nombre).isEmpty()) {
            Rol rol = new Rol();
            rol.setNombre(nombre);
            rolRepository.save(rol);
        }
    }
}