package br.com.tarifas.tarifasapi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.tarifas.tarifasapi.domain.entity.TabelaTarifaria;
import br.com.tarifas.tarifasapi.repository.TabelaTarifariaRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tabelas-tarifarias")
@RequiredArgsConstructor
public class TabelaTarifariaController {

    private final TabelaTarifariaRepository repository;

    @GetMapping
    public List<TabelaTarifaria> listar() {
        return repository.findAll();
    }

    @PostMapping
    public TabelaTarifaria criar(@RequestBody @Valid TabelaTarifaria tabela) {
        return repository.save(tabela);
    }
}

