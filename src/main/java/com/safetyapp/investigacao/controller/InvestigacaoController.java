package com.safetyapp.investigacao.controller;

import com.safetyapp.investigacao.model.Investigacao;
import com.safetyapp.investigacao.repository.InvestigacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/investigacoes")
@CrossOrigin(origins = "*") // IMPORTANTE: Permite o Frontend falar com o Backend
public class InvestigacaoController {

    @Autowired
    private InvestigacaoRepository repository;

    @GetMapping
    public List<Investigacao> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Investigacao criar(@RequestBody Investigacao investigacao) {
        investigacao.setDataOcorrencia(LocalDateTime.now());
        investigacao.setStatus("ABERTA");
        return repository.save(investigacao);
    }
}