package com.fag.lucasmartins.arquitetura_software.model.service.impl;

import org.springframework.stereotype.Service;

import com.fag.lucasmartins.arquitetura_software.model.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.model.repository.ProdutoRepository;
import com.fag.lucasmartins.arquitetura_software.model.service.ProdutoService;

@Service
public class ProdutoServiceImpl implements ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoServiceImpl(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }


    @Override
    public ProdutoBO criarProduto(ProdutoBO produtoBO) {
        if (!produtoBO.produtoPremium()) {
            throw new IllegalArgumentException("Produto Premium não pode custar menos de R$100");
        }

        Double precoFinal = produtoBO.calcularPrecoFinal();
        produtoBO.setPreco(precoFinal);

        return (ProdutoBO) produtoRepository.save(produtoBO);
    }
}
