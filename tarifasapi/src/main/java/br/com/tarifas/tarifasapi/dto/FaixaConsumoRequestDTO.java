package br.com.tarifas.tarifasapi.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FaixaConsumoRequestDTO {

    private Integer limiteInferior;
    private Integer limiteSuperior;
    private BigDecimal valor;

    private Long tarifaCategoriaId;
}