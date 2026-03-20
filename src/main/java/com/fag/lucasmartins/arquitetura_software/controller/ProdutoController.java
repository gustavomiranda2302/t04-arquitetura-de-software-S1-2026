package com.fag.lucasmartins.arquitetura_software.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.fag.lucasmartins.arquitetura_software.controller.mapper.ProdutoDTOMapper;
import com.fag.lucasmartins.arquitetura_software.model.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.model.service.ProdutoService;

import com.fag.lucasmartins.arquitetura_software.view.ProdutoDTO;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;    
}
   @PostMapping
    public ResponseEntity<ProdutoDTO> criarProduto(@Validated @RequestBody ProdutoDTO dto) {
        ProdutoBO produtoBO = (ProdutoBO) ProdutoDTOMapper.toBo(dto);

        ProdutoBO produtoCriadoBO = (ProdutoBO) produtoService.criarProduto(produtoBO);

        ProdutoDTO produtoCriadoDTO = ProdutoDTOMapper.toDto(produtoCriadoBO);

        return ResponseEntity
                .status(201)
                .body(produtoCriadoDTO);
    }
}


