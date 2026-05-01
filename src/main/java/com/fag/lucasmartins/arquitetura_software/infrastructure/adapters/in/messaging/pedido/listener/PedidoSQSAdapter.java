package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PedidoServicePort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.dto.PedidoEventDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.mapper.PedidoEventDTOMapper;

import io.awspring.cloud.sqs.annotation.SqsListener;


@Component
public class PedidoSQSAdapter {
        private static final Logger log = LoggerFactory.getLogger(PedidoSQSAdapter.class);

    
    
    
    private final PedidoServicePort pedidoServicePort;
    public PedidoSQSAdapter(PedidoServicePort pedidoServicePort){
        this.pedidoServicePort = pedidoServicePort;

    } 

    @SqsListener(value="T04N_GUSTAVO_MIRANDA_DOS_SANTOS.fifo")
    public void receberMensagem(PedidoEventDTO dto){
        try {
            log.info("Evento de pedido recebido via SQS- customerId: {}", dto.getCustomerId());
           final PedidoBO pedido =  PedidoEventDTOMapper.toBO(dto);
           final PedidoBO pedidoSalvo = pedidoServicePort.criarPedido(pedido);
           log.info("Pedido processado com sucesso via SQS - pedidoId: {}", pedidoSalvo.getId()); 
        } catch (Exception e) {
            log.error("Erro ao processar evento de pedido via SQS - customerId: {}", dto.getCustomerId(), e);
            throw e;

        }

    }
    
}
