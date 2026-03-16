package com.fag.lucasmartins.arquitetura_software.controller.mapper;

import com.fag.lucasmartins.arquitetura_software.model.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.view.ProdutoDTO;

public class ProdutoDTOMapper {

    private ProdutoDTOMapper() {

    }

    public static ProdutoBO toBo(ProdutoDTO dto) {
        return new ProdutoBO(dto.getNome(), dto.getPreco(), dto.getEstoque());

    }

    public static ProdutoDTO toDto(ProdutoBO bo) {
        return new ProdutoDTO(bo.getNome(), bo.getPreco(), bo.getEstoque());
    }
}
