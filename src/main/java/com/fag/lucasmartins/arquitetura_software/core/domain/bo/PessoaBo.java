package com.fag.lucasmartins.arquitetura_software.core.domain.bo;
import java.time.LocalDate;
import java.time.Period;
import java.util.UUID;

import com.fag.lucasmartins.arquitetura_software.core.domain.exceptions.DomainException;

public class PessoaBo {
      private String nome;
        private String cpf;   
        private LocalDate dataNascimento;   
        private String email;
        private String telefone;
        private UUID id = UUID.randomUUID();

        
        public void validarIdade(){
            if (this.dataNascimento == null){
                throw new DomainException("Data de nascimento é obrigatória");
            }
            int idade = Period.between(this.dataNascimento, LocalDate.now()).getYears();
            if (idade < 18){
                throw new DomainException("Idade deve ser maior ou igual a 18");
            }
        }
        public void validarCpf(){
            if (this.cpf == null || this.cpf.isEmpty() || this.cpf.length() != 11){
                throw new DomainException("CPF inválido");
            }
        }
        public void validarTelefone(){
            if(this.telefone == null || this.telefone.isEmpty()){
                throw new DomainException("Telefone é obrigatório");
            }
            this.telefone = this.telefone.replaceAll("\\D", "");
            if(this.telefone.length() != 11){
                throw new DomainException("Telefone inválido");
            }
        }
        public void validarEmail(){
            if(this.email == null || this.email.isEmpty()){
                throw new DomainException("Email é obrigatório");
            }
            if(!this.email.contains("@") || !this.email.contains(".")){
                throw new DomainException("Email inválido");
            }
        }


        
        public String getNome() {
            return nome;
        }
        public void setNome(String nome) {
            this.nome = nome;
        }
        public String getCpf() {
            return cpf;
        }
        public void setCpf(String cpf) {
            this.cpf = cpf;
        }
        public LocalDate getDataNascimento() {
            return dataNascimento;
        }
        public void setDataNascimento(LocalDate dataNascimento) {
            this.dataNascimento = dataNascimento;
        }
        public String getEmail() {
            return email;
        }
        public void setEmail(String email) {
            this.email = email;
        }
        public String getTelefone() {
            return telefone;
        }
        public void setTelefone(String telefone) {
            this.telefone = telefone;
        }
        public UUID getId() {
            return id;
        }
        




}
