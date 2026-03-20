package com.fag.lucasmartins.arquitetura_software.model.bo;

public class ProdutoBO {

    private String nome;
    private Double preco;
    private Integer estoque;

    public ProdutoBO(String nome, Double preco, Integer estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public boolean produtoPremium() {
        return nome != null && nome.toLowerCase().contains("premium") && preco >= 100.0;
    }

    public double calcularPrecoFinal() {
        if (estoque != null && estoque >= 50) {
            return preco - (preco * 0.1);
        }
        return preco;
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

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }
}