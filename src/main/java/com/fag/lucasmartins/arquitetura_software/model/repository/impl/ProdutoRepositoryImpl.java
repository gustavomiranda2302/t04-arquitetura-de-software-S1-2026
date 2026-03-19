package com.fag.lucasmartins.arquitetura_software.model.repository.impl;

import org.springframework.stereotype.Component;

import com.fag.lucasmartins.arquitetura_software.model.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.model.repository.ProdutoRepository;
import com.fag.lucasmartins.arquitetura_software.model.repository.entity.ProdutoEntity;
import com.fag.lucasmartins.arquitetura_software.model.repository.jpa.ProdutoRepositoryJpa;
import com.fag.lucasmartins.arquitetura_software.model.repository.mapper.ProdutoEntityMapper;

@Component
public abstract class ProdutoRepositoryImpl implements ProdutoRepository {
    private final  ProdutoRepositoryJpa produtoRepositoryJpa;
    public ProdutoRepositoryImpl(ProdutoRepositoryJpa produtoRepositoryJpa) {
        this.produtoRepositoryJpa = produtoRepositoryJpa;
    }
    public ProdutoBO save(ProdutoBO produtoBO) {
        ProdutoEntity entity = ProdutoEntityMapper.toEntity(produtoBO);
        ProdutoEntity pe = (ProdutoEntity) produtoRepositoryJpa.save(entity);
        return (ProdutoBO) ProdutoEntityMapper.toBO(pe);
    }

}
