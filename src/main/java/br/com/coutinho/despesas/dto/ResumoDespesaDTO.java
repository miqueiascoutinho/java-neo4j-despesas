package br.com.coutinho.despesas.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public record ResumoDespesaDTO(
        String nomeCategoria,
        int quantidadeTransacoes,
        Long valorTotalCentavos
) {
    @JsonProperty("valorTotal")
    public BigDecimal valorTotal() {
        return valorTotalCentavos == null
                ? BigDecimal.ZERO
                : BigDecimal.valueOf(valorTotalCentavos, 2);
    }
}
