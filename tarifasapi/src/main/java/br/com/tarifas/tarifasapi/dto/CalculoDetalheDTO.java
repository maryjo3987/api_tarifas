package br.com.tarifas.tarifasapi.dto;

import java.math.BigDecimal;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CalculoDetalheDTO {

    private String faixa;
    private Integer consumoNaFaixa;
    private BigDecimal valorUnitario;
    private BigDecimal subtotal;
}

