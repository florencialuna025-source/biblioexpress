package com.example.biblioexpress.service;

import java.util.Collection;

import org.springframework.stereotype.Service;

import com.example.biblioexpress.model.Socio;
import com.example.biblioexpress.repository.BibliotecaRepository;

@Service
public class SocioService {

    private final BibliotecaRepository repository;

    public SocioService(BibliotecaRepository repository) {
        this.repository = repository;
    }

    public Collection<Socio> listarSocios() {
        return repository.getSocios().values();
    }

    public Socio buscarPorId(int id) {
        return repository.getSocios().get(id);
    }
}