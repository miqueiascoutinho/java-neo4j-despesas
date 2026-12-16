package br.com.coutinho.despesas.entity;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDate;
import java.util.UUID;

@Node("Despesa")
public class Despesa{
        @Id
        @GeneratedValue(GeneratedValue.UUIDGenerator.class)
        private UUID id;

        private LocalDate data;
        private Long valorCentavos;
        private String descricao;

        @Relationship(type = "NA_CATEGORIA", direction = Relationship.Direction.OUTGOING)
        private Categoria categoria;

        @Relationship(type = "PAGA_COM", direction = Relationship.Direction.OUTGOING)
        private MeioPagamento meioPagamento;

        @Relationship(type = "GASTA_POR", direction = Relationship.Direction.OUTGOING)
        private Pessoa pessoa;

        public Despesa(UUID id, LocalDate data, Long valorCentavos, String descricao, Categoria categoria, MeioPagamento meioPagamento, Pessoa pessoa) {
                this.id = id;
                this.data = data;
                this.valorCentavos = valorCentavos;
                this.descricao = descricao;
                this.categoria = categoria;
                this.meioPagamento = meioPagamento;
                this.pessoa = pessoa;
        }

        public String getDescricao() {
                return descricao;
        }

        public void setDescricao(String descricao) {
                this.descricao = descricao;
        }

        public UUID getId() {
                return id;
        }

        public void setId(UUID id) {
                this.id = id;
        }

        public LocalDate getData() {
                return data;
        }

        public void setData(LocalDate data) {
                this.data = data;
        }

        public Long getValorCentavos() {
                return valorCentavos;
        }

        public void setValorCentavos(Long valorCentavos) {
                this.valorCentavos = valorCentavos;
        }

        public Categoria getCategoria() {
                return categoria;
        }

        public void setCategoria(Categoria categoria) {
                this.categoria = categoria;
        }

        public MeioPagamento getMeioPagamento() {
                return meioPagamento;
        }

        public void setMeioPagamento(MeioPagamento meioPagamento) {
                this.meioPagamento = meioPagamento;
        }

        public Pessoa getPessoa() {
                return pessoa;
        }

        public void setPessoa(Pessoa pessoa) {
                this.pessoa = pessoa;
        }
}
