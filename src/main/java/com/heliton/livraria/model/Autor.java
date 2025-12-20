package com.heliton.livraria.model;


import java.util.HashSet;
import java.util.Set;


public class Autor {


    private Integer id;

    private String nome;

    private Set<Livro> livros = new HashSet<Livro>();

    public Autor(String nome) {
        this.nome = nome;
    }

    public Autor() {
    }

    public Autor(Integer id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Set<Livro> getLivros() {
        return livros;
    }
}
