package br.com.coutinho.despesas.repository;

import br.com.coutinho.despesas.dto.CategoriaRootDTO;
import br.com.coutinho.despesas.entity.Categoria;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;

import java.util.List;

public interface CategoriaRepository extends Neo4jRepository<Categoria, String> {
    @Query("""
            MATCH (pai:Categoria)
            WHERE NOT (pai)-[:SUBCATEGORIA_DE]->()
            OPTIONAL MATCH (filho:Categoria)-[:SUBCATEGORIA_DE]->(pai)
            RETURN pai.id AS id,
                   pai.nome AS nome,
                   collect(filho {.id, .nome}) AS subcategorias
            """)
    List<CategoriaRootDTO> listarCategoriasRoot();
}
