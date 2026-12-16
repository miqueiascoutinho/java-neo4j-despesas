package br.com.coutinho.despesas.entity;

import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;

@Node("MeioPagamento")
public class MeioPagamento {
    @Id
    private String nome;

    public MeioPagamento(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {}
}
