package com.dest1.cinequinteto.controller;

import com.dest1.cinequinteto.model.Sessao;
import com.dest1.cinequinteto.repository.SessaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sessoes")
public class SessaoController {
    @Autowired
    private SessaoRepository repositorio;

    @GetMapping
    public List<Sessao> mostrar() {
        return repositorio.findAll();
    }

    @PostMapping
    public Sessao criar(@RequestBody Sessao sessao) {
        sessao.setId(null);
        return repositorio.save(sessao);
    }
}

