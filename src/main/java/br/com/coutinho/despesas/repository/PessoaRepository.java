package br.com.coutinho.despesas.repository;

import br.com.coutinho.despesas.entity.Pessoa;
import org.springframework.data.neo4j.repository.Neo4jRepository;

public interface PessoaRepository extends Neo4jRepository<Pessoa, String> {
}
