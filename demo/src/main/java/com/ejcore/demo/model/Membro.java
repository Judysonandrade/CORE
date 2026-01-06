package com.ejcore.demo.model;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;


@Entity @Data

public class Membro{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String sobrenome;
    private String cpf;
    private String rg;    
    private LocalDate dataNascimento; 
    private String setor;  
    private String gerente;
    private String email;
    private String telefone;
}
