package br.com.coutinho.despesas.dto;

public record CategoriaDTO(
        String nome,
        CategoriaDTO categoriaPai
) {
}
