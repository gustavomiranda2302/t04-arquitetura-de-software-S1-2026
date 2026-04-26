package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.mapper;
import java.util.ArrayList;
import java.util.List;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoProdutoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.dto.PedidoEventDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.dto.PedidoEventDTO.OrderItemDTO;

public class PedidoEventDTOMapper {

    public static PedidoBO toBO(PedidoEventDTO dto){
        PedidoBO bo = new PedidoBO();
        PessoaBO pbo = new PessoaBO(); 
        pbo.setId(Integer.parseInt(dto.getCustomerId()));
        List<PedidoProdutoBO> pedidoProdutoList = new ArrayList<>();
        if(dto.getOrderItems() != null){
        for(OrderItemDTO item : dto.getOrderItems()){
            PedidoProdutoBO pedidoProdutoBO = new PedidoProdutoBO();
            ProdutoBO produtoBO = new ProdutoBO();
            produtoBO.setId(item.getSku());
            pedidoProdutoBO.setProduto(produtoBO);
            pedidoProdutoBO.setQuantidade(item.getAmount());
            pedidoProdutoList.add(pedidoProdutoBO);


        }
        
        bo.setItens(pedidoProdutoList);

        
        bo.setCep(dto.getZipCode());
        bo.setPessoa(pbo);















    }
    return bo;
    
}
}
