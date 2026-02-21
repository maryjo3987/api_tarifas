package br.com.tarifas.tarifasapi.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FaixaConsumoResponseDTO {

    private Long id;
    private Integer limiteInferior;
    private Integer limiteSuperior;
    private BigDecimal valor;

    private Long tarifaCategoriaId;
    private String nomeCategoria;
}
