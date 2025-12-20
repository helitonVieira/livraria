package com.heliton.livraria.model;

import java.util.HashSet;
import java.util.Set;


public class Assunto {


    private Integer id;

    private String descricao;

     private Set<Livro> livros = new HashSet<Livro>();

    public Assunto(String descricao) {
        this.descricao = descricao;
    }

    protected Assunto() {

    }

    public Assunto(Integer id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }

    public Integer getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public Set<Livro> getLivros() {
        return livros;
    }
}
