package gerenciamentoLibraries.domain;


import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "acervo_bb")
    public class Acervo {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String nomeObra;
        private String nomeAutor;
        private String editora;
        private LocalDateTime dataCriacao;
        private LocalDateTime dataAtualizacao;
        private String genero;
        private String registro;
        private String idioma;
        private String sinopse;

        @Enumerated(EnumType.STRING)
        private StatusItem statusItem;


        public Acervo() {}


        public enum StatusItem {
            DISPONIVEL("Disponível"),
            EMPRESTADO("Emprestado"),
            INDISPONIVEL("Indisponível");

            private String valor;
            StatusItem(String valor) { this.valor = valor; }

            @JsonValue
            public String getValor() { return valor; }
        }


        public Long getId(){return id;}
        public void setId(Long id){this.id=id;}

        public String getNomeObra(){return nomeObra;}
        public void setNomeObra(String nomeObra){this.nomeObra=nomeObra;}

        public String getNomeAutor(){return nomeAutor;}
        public void setNomeAutor(String nomeAutor) {this.nomeAutor=nomeAutor;}

        public String getEditora(){return editora;}
        public void setEditora(String editora){this.editora=editora;}

        public LocalDateTime getDataCriacao(){return dataCriacao;}
        public void setDataCriacao(LocalDateTime dataCriacao){this.dataCriacao=dataCriacao;}

        public LocalDateTime getDataAtualizacao(){return dataAtualizacao;}
        public void setDataAtualizacao(LocalDateTime dataAtualizacao){this.dataAtualizacao=dataAtualizacao;}

        public String getGenero(){return genero;}
        public void setGenero(String genero){this.genero=genero;}

        public String getRegistro(){return registro;}
        public void setRegistro(String registro){this.registro=registro;}

        public String getIdioma(){return idioma;}
        public void setIdioma(String idioma){this.idioma=idioma;}

        public String getSinopse(){return sinopse;}
        public void setSinopse(String sinopse){this.sinopse=sinopse;}

        public StatusItem getStatusItem(){return statusItem;}
        public void setStatusItem(StatusItem statusItem){this.statusItem=statusItem;}
    }