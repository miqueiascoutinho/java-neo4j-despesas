package br.com.coutinho.despesas.dto;

public record CategoriaDTO(
        String id,
        String nome,
        CategoriaDTO categoriaPai
) {
}
