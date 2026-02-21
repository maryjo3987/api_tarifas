package br.com.tarifas.tarifasapi.service;

import lombok.RequiredArgsConstructor;
import br.com.tarifas.tarifasapi.domain.entity.FaixaConsumo;
import br.com.tarifas.tarifasapi.domain.entity.TarifaCategoria;
import br.com.tarifas.tarifasapi.dto.FaixaConsumoRequestDTO;
import br.com.tarifas.tarifasapi.dto.FaixaConsumoResponseDTO;
import br.com.tarifas.tarifasapi.mapper.FaixaConsumoMapper;
import br.com.tarifas.tarifasapi.repository.FaixaConsumoRepository;
import br.com.tarifas.tarifasapi.repository.TarifaCategoriaRepository;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FaixaConsumoService {

    private final FaixaConsumoRepository repository;
    private final TarifaCategoriaRepository tarifaCategoriaRepository;


    public List<FaixaConsumoResponseDTO> listarTodas() {

        List<FaixaConsumo> lista = repository.findAll();

        return lista.stream()
                .map(FaixaConsumoMapper::toResponse)
                .collect(Collectors.toList());
    }
@Transactional
public FaixaConsumoResponseDTO criar(FaixaConsumoRequestDTO dto) {

    TarifaCategoria categoria = tarifaCategoriaRepository
            .findById(dto.getTarifaCategoriaId())
            .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

    FaixaConsumo entity = FaixaConsumoMapper.toEntity(dto, categoria);

    FaixaConsumo salvo = repository.save(entity);

    return FaixaConsumoMapper.toResponse(salvo);
}

}

