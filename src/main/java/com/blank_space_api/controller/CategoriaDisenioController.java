package com.blank_space_api.controller;

import com.blank_space_api.dto.CategoriaDisenioResponse;
import com.blank_space_api.model.CategoriaDisenio;
import com.blank_space_api.repository.CategoriaDisenioRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/categorias-diseño")
public class CategoriaDisenioController {

    private final CategoriaDisenioRepository categoriaDisenioRepository;

    public CategoriaDisenioController(CategoriaDisenioRepository categoriaDisenioRepository) {
        this.categoriaDisenioRepository = categoriaDisenioRepository;
    }

    @GetMapping
    public List<CategoriaDisenioResponse> listar() {
        List<CategoriaDisenioResponse> respuesta = new ArrayList<>();
        for (CategoriaDisenio categoriaDisenio : categoriaDisenioRepository.findAll()) {
            respuesta.add(CategoriaDisenioResponse.desde(categoriaDisenio));
        }
        return respuesta;
    }
}