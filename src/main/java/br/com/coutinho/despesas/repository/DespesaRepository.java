package br.com.coutinho.despesas.repository;

import br.com.coutinho.despesas.dto.ResumoDespesaDTO;
import br.com.coutinho.despesas.entity.Despesa;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;

import java.util.List;
import java.util.UUID;

public interface DespesaRepository extends Neo4jRepository<Despesa, UUID> {
    @Query("""
            MATCH (d:Despesa)-[ :NA_CATEGORIA]->(c:Categoria)
            MATCH (d)-[ :PAGA_COM]->(mp :MeioPagamento)
            RETURN c.nome AS nomeCategoria, count(DISTINCT d) as quantidadeTransacoes, sum(d.valorCentavos) AS valorTotalCentavos
            ORDER BY valorTotalCentavos DESC LIMIT 10
            """)
    List<ResumoDespesaDTO> topDespesasPorCategoria();
}
