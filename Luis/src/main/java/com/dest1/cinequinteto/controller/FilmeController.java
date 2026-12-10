package com.dest1.cinequinteto.controller;

import com.dest1.cinequinteto.model.Filme;
import com.dest1.cinequinteto.repository.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/filmes")
public class FilmeController {
    @Autowired
    private FilmeRepository repositorio;

    @GetMapping
    public List<Filme> mostrar() {
        return repositorio.findAll();
    }

    @PostMapping
    public Filme criar(@RequestBody Filme filme) {
        filme.setId(null);
        return repositorio.save(filme);
    }
}

