package br.com.tarifas.tarifasapi.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.tarifas.tarifasapi.domain.entity.FaixaConsumo;
import br.com.tarifas.tarifasapi.domain.entity.TarifaCategoria;
import br.com.tarifas.tarifasapi.dto.CalculoDetalheDTO;
import br.com.tarifas.tarifasapi.dto.CalculoRequestDTO;
import br.com.tarifas.tarifasapi.dto.CalculoResponseDTO;
import br.com.tarifas.tarifasapi.repository.TarifaCategoriaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CalculoTarifaService {

    private final TarifaCategoriaRepository categoriaRepository;

@Transactional(readOnly = true)
public CalculoResponseDTO calcular(CalculoRequestDTO request) {

    TarifaCategoria categoria = categoriaRepository.findById(request.getCategoriaId())
            .orElseThrow(() -> new RuntimeException("Categoria não encontrada"));

    List<FaixaConsumo> faixas = categoria.getFaixasConsumo();

    // ordena pelas faixas corretamente
    faixas.sort(Comparator.comparing(FaixaConsumo::getLimiteInferior));

    int consumoInformado = request.getConsumo();
    int consumoRestante = consumoInformado;

    BigDecimal total = BigDecimal.ZERO;
    List<CalculoDetalheDTO> detalhes = new ArrayList<>();

    for (FaixaConsumo faixa : faixas) {

        if (consumoRestante <= 0) break;

        int inicioFaixa = faixa.getLimiteInferior();
        int fimFaixa = faixa.getLimiteSuperior();

        int tamanhoFaixa = fimFaixa - inicioFaixa;
        int consumoNaFaixa = Math.min(consumoRestante, tamanhoFaixa);

        if (consumoNaFaixa <= 0) continue;

        BigDecimal subtotal = faixa.getValor()
                .multiply(BigDecimal.valueOf(consumoNaFaixa));

        total = total.add(subtotal);

        CalculoDetalheDTO detalhe = new CalculoDetalheDTO();
        detalhe.setLimiteInferior(inicioFaixa);
        detalhe.setLimiteSuperior(fimFaixa);
        detalhe.setQuantidade(consumoNaFaixa);
        detalhe.setValor(faixa.getValor());
        detalhe.setSubtotal(subtotal);

        detalhes.add(detalhe);

        consumoRestante -= consumoNaFaixa;
    }

    CalculoResponseDTO response = new CalculoResponseDTO();
    response.setCategoria(categoria.getCategoria().name());
    response.setConsumo(consumoInformado);
    response.setValorTotal(total);
    response.setDetalhes(detalhes);

    return response;
}
}
