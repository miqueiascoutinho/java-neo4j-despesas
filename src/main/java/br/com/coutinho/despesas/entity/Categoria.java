package br.com.coutinho.despesas.entity;

import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

@Node("Categoria")
public class Categoria {

        @Id
        private String id; // ex.: "transporte/combustivel"

        private String nome;

        @Relationship(type = "SUBCATEGORIA_DE", direction = Relationship.Direction.OUTGOING)
        private Categoria categoriaPai;


        public Categoria(String id, String nome, Categoria categoriaPai) {
                this.id = id;
                this.nome = nome;
                this.categoriaPai = categoriaPai;
        }

        public String getId() {
                return id;
        }

        public void setId(String id) {
                this.id = id;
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