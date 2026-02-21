package br.com.tarifas.tarifasapi.mapper;

import br.com.tarifas.tarifasapi.domain.entity.FaixaConsumo;
import br.com.tarifas.tarifasapi.domain.entity.TarifaCategoria;
import br.com.tarifas.tarifasapi.dto.FaixaConsumoRequestDTO;
import br.com.tarifas.tarifasapi.dto.FaixaConsumoResponseDTO;

public class FaixaConsumoMapper {

    public static FaixaConsumo toEntity(FaixaConsumoRequestDTO dto, TarifaCategoria categoria) {

        FaixaConsumo entity = new FaixaConsumo();

        entity.setLimiteInferior(dto.getLimiteInferior());
        entity.setLimiteSuperior(dto.getLimiteSuperior());
        entity.setValor(dto.getValor());

        entity.setTarifaCategoria(categoria);

        return entity;
    }

    public static FaixaConsumoResponseDTO toResponse(FaixaConsumo entity) {

        FaixaConsumoResponseDTO dto = new FaixaConsumoResponseDTO();

        dto.setId(entity.getId());
        dto.setLimiteInferior(entity.getLimiteInferior());
        dto.setLimiteSuperior(entity.getLimiteSuperior());
        dto.setValor(entity.getValor());

        dto.setTarifaCategoriaId(entity.getTarifaCategoria().getId());
        dto.setNomeCategoria(entity.getTarifaCategoria().getCategoria().name());

        return dto;
    }
}