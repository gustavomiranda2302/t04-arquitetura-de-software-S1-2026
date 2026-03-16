package com.fag.lucasmartins.arquitetura_software.view;

public class ProdutoDTO {
    private String nome;
    private Double preco;
    private Integer estoque;

    public ProdutoDTO(String nome, Double preco, Integer estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getNome() {
        return nome;
    }

    public Double getPreco() {
        return preco;
    }

    public Integer getEstoque() {
        return estoque;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public void setPreco(Double preco){
        this.preco = preco;
    }
    public void setEstoque(Integer estoque){
        this.estoque = estoque;
    }
}
