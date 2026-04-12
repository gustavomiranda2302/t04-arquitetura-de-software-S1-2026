package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.entity;
import javax.persistence.*;
import java.util.UUID;
import java.time.LocalDate;


    @Entity
    @Table (name = "tb_pessoa")
    
public class PessoaEntity {
      @Id
      @GeneratedValue(strategy = GenerationType.AUTO)
      @Column(columnDefinition = "uuid", updatable = false, nullable = false)
        private UUID id = UUID.randomUUID();
        private String nome;
        private String cpf;   
        private LocalDate dataNascimento;   
        private String email;
        private String telefone;
        
        public UUID getId(){
            return id;
        }
        public void setId(UUID id){
            this.id = id;
        }
        public String getNome(){
            return nome;
        }
        public void setNome(String nome){
            this.nome = nome;
        }
        public String getCpf(){
            return cpf;
        }
        public void setCpf(String cpf){
            this.cpf = cpf;
        }
        public LocalDate getdataNascimento(){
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

        
}
