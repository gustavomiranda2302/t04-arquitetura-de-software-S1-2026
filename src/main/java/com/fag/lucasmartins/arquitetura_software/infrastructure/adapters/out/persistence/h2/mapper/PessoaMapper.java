package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.mapper;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.entity.PessoaEntity;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBo;
public class PessoaMapper {
    private PessoaMapper(){

    }
    public static PessoaEntity toEntity(PessoaBo pessoaBo){
        PessoaEntity pessoaEntity = new PessoaEntity();
        pessoaEntity.setNome(pessoaBo.getNome());
        pessoaEntity.setCpf(pessoaBo.getCpf());
        pessoaEntity.setDataNascimento(pessoaBo.getDataNascimento());
        pessoaEntity.setEmail(pessoaBo.getEmail());
        pessoaEntity.setTelefone(pessoaBo.getTelefone());

        return pessoaEntity;
    }
    public static PessoaBo toBo(PessoaEntity pessoaEntity){
        PessoaBo pessoaBo = new PessoaBo();
        pessoaBo.setNome(pessoaEntity.getNome());
        pessoaBo.setCpf(pessoaEntity.getCpf());
        pessoaBo.setDataNascimento(pessoaEntity.getdataNascimento());
        pessoaBo.setEmail(pessoaEntity.getEmail());
        pessoaBo.setTelefone(pessoaEntity.getTelefone());

        return pessoaBo;
}



}