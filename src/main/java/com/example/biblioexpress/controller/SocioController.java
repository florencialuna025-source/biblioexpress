package com.example.biblioexpress.controller;

import com.example.biblioexpress.model.Socio;
import com.example.biblioexpress.service.SocioService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/api/socios")
public class SocioController {

    private final SocioService socioService;

    public SocioController(SocioService socioService) {
        this.socioService = socioService;
    }

    @GetMapping
    public Collection<Socio> listar() {
        return socioService.listarSocios();
    }

    @GetMapping("/{id}")
    public Socio buscarPorId(@PathVariable int id) {
        return socioService.buscarPorId(id);
    }
}