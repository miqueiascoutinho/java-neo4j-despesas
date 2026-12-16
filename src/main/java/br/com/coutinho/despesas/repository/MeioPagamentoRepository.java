package br.com.coutinho.despesas.repository;

import br.com.coutinho.despesas.entity.MeioPagamento;
import org.springframework.data.neo4j.repository.Neo4jRepository;

public interface MeioPagamentoRepository extends Neo4jRepository<MeioPagamento, String> {
}
