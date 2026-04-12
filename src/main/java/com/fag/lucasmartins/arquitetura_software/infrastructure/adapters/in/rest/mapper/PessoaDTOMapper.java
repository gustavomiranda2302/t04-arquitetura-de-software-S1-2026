package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.mapper;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBo;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaDTO;

public class PessoaDTOMapper {
    private PessoaDTOMapper() {
    }
    public static PessoaBo toBo(PessoaDTO dto) {
        final PessoaBo pessoaBo = new PessoaBo();
        pessoaBo.setNome(dto.getNomeCompleto());
        pessoaBo.setDataNascimento(dto.getDataNascimento());
        pessoaBo.setEmail(dto.getEmail());
        pessoaBo.setTelefone(dto.getTelefone());
        pessoaBo.setCpf(dto.getCpf());
        return pessoaBo;
    }

    public static PessoaDTO toDto(PessoaBo bo) {
        final PessoaDTO pessoaDTO = new PessoaDTO();
        pessoaDTO.setCpf(bo.getCpf());
        pessoaDTO.setNomeCompleto(bo.getNome());
        pessoaDTO.setDataNascimento(bo.getDataNascimento());
        pessoaDTO.setEmail(bo.getEmail());
        pessoaDTO.setTelefone(bo.getTelefone());
        pessoaDTO.setId(bo.getId());
        return pessoaDTO;
    }

}