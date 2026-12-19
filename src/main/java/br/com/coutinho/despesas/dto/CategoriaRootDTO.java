package br.com.coutinho.despesas.dto;

import java.util.List;

public record CategoriaRootDTO(
        String id,
        String nome,
        List<CategoriaRootDTO> subcategorias
) {
    public CategoriaRootDTO {
        subcategorias = subcategorias == null ? List.of() : List.copyOf(subcategorias);
    }
}