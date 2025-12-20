package com.heliton.livraria.model;



import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;


public class Livro {


    private Integer id;

    private String titulo;
    private String editora;
    private Integer edicao;
    private Integer anoPublicacao;
    private BigDecimal valor;

    private Set<Autor> autores = new HashSet<Autor>();

    private Set<Assunto> assuntos = new HashSet<Assunto>();

    public Livro() {
    }

    public Livro(
            Integer id,
            String titulo,
            String editora,
            Integer edicao,
            Integer anoPublicacao,
            BigDecimal valor
    ) {
        this.id = id;
        this.titulo = titulo;
        this.editora = editora;
        this.edicao = edicao;
        this.anoPublicacao = anoPublicacao;
        this.valor = valor;
    }

    // Getters

    public Integer getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getEditora() {
        return editora;
    }

    public Integer getEdicao() {
        return edicao;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public Set<Autor> getAutores() {
        return autores;
    }

    public Set<Assunto> getAssuntos() {
        return assuntos;
    }
}

