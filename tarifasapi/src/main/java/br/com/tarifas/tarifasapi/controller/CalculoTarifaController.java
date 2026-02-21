package br.com.tarifas.tarifasapi.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.tarifas.tarifasapi.dto.CalculoRequestDTO;
import br.com.tarifas.tarifasapi.dto.CalculoResponseDTO;
import br.com.tarifas.tarifasapi.service.CalculoTarifaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/calculos")
@RequiredArgsConstructor
public class CalculoTarifaController {

    private final CalculoTarifaService service;

    @PostMapping
    public CalculoResponseDTO calcular(@RequestBody @Valid CalculoRequestDTO request) {
        return service.calcular(request);
    }
}

