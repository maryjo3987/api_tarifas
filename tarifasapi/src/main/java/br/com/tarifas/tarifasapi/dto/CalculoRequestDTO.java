package br.com.tarifas.tarifasapi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CalculoRequestDTO {

    @NotNull(message = "O ID da categoria é obrigatório")
    private Long categoriaId;

    @NotNull(message = "O consumo é obrigatório")
    @Min(value = 0, message = "O consumo deve ser maior ou igual a zero")
    private Integer consumo;
}

