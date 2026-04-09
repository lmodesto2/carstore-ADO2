package com.example.carstore.model;

public class Car {
    private Long id;
    private String nome;
    private String marca;
    private int ano;

    public Car() {}

    public Car(Long id, String nome, String marca, int ano) {
        this.id = id;
        this.nome = nome;
        this.marca = marca;
        this.ano = ano;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }
}