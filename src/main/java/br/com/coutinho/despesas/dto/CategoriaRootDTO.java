package br.com.coutinho.despesas.dto;

import java.util.List;

public record CategoriaRootDTO(
        String id,
        String nome,
        List<CategoriaRootDTO> subcategorias
) {
}
