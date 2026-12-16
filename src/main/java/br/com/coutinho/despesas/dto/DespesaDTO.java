package br.com.coutinho.despesas.dto;

import java.time.LocalDate;

public record DespesaDTO(String categoria, String descricao, LocalDate data, Long valor, String meioPagamento, String pessoa) {
}
