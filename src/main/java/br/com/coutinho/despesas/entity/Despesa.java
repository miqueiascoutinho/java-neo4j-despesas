package br.com.coutinho.despesas.entity;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;

import java.time.LocalDate;

@Node("despesa")
public record Despesa(
        @Id
        @GeneratedValue(GeneratedValue.UUIDGenerator.class)
        Long id,
        LocalDate data,
        Long valorCentavos,
        Categoria categoria
) {
}
