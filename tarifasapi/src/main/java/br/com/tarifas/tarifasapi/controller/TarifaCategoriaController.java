package br.com.tarifas.tarifasapi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.tarifas.tarifasapi.domain.entity.TarifaCategoria;
import br.com.tarifas.tarifasapi.repository.TarifaCategoriaRepository;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tarifas-categoria")
@RequiredArgsConstructor
public class TarifaCategoriaController {

    private final TarifaCategoriaRepository repository;

    @GetMapping
    public List<TarifaCategoria> listar() {
        return repository.findAll();
    }

    @PostMapping
    public TarifaCategoria criar(@RequestBody TarifaCategoria categoria) {
        return repository.save(categoria);
    }
}

