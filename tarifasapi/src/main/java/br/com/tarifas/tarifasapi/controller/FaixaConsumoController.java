package br.com.tarifas.tarifasapi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.tarifas.tarifasapi.dto.FaixaConsumoRequestDTO;
import br.com.tarifas.tarifasapi.dto.FaixaConsumoResponseDTO;
import br.com.tarifas.tarifasapi.service.FaixaConsumoService;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/faixas-consumo")
@RequiredArgsConstructor
public class FaixaConsumoController {

    private final FaixaConsumoService service;

    @GetMapping
    public List<FaixaConsumoResponseDTO> listar() {
        return service.listarTodas();
    }

    @PostMapping
    public FaixaConsumoResponseDTO criar(@RequestBody FaixaConsumoRequestDTO dto) {
        return service.criar(dto);
    }
}


