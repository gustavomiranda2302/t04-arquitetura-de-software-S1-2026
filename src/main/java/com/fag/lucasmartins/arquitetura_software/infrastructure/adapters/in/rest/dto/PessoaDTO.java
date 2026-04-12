package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto;
import java.util.UUID;
import java.time.LocalDate;

public class PessoaDTO {

    private String nomeCompleto;
    private String cpf;   
    private LocalDate dataNascimento;   
    private String email;
    private String telefone;
    private UUID id;
  


   public String getNomeCompleto() {
    return nomeCompleto;
}
public void setNomeCompleto(String nomeCompleto) {
    this.nomeCompleto = nomeCompleto;
}
    public String getCpf(){
        return cpf;
    }
    public void setCpf(String cpf){
        this.cpf = cpf;
    }
    public LocalDate getDataNascimento(){
        return dataNascimento;
    }
    public void setDataNascimento(LocalDate dataNascimento){
        this.dataNascimento = dataNascimento;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public String getTelefone(){
        return telefone;
    }
    public void setTelefone(String telefone){
        this.telefone = telefone;
    }
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
    this.id = id;
}

}
