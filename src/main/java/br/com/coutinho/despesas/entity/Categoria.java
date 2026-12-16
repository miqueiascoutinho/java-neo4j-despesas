package br.com.coutinho.despesas.entity;

import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

@Node("Categoria")
public class Categoria {
        @Id
        private String nome;

        @Relationship(type = "SUBCATEGORIA_DE", direction = Relationship.Direction.OUTGOING)
        private Categoria categoriaPai;


        public Categoria(String nome, Categoria categoriaPai) {
                this.nome = nome;
                this.categoriaPai = categoriaPai;
        }

        public String getNome() {
                return nome;
        }

        public void setNome(String nome) {
                this.nome = nome;
        }

        public Categoria getCategoriaPai() {
                return categoriaPai;
        }

        public void setCategoriaPai(Categoria categoriaPai) {
                this.categoriaPai = categoriaPai;
        }
}