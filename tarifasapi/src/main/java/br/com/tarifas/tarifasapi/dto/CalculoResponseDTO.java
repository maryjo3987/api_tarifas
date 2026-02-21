package br.com.tarifas.tarifasapi.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CalculoResponseDTO {

    private String categoria;
    private Integer consumoTotal;
    private List<CalculoDetalheDTO> detalhamento;
    private BigDecimal total;
}

