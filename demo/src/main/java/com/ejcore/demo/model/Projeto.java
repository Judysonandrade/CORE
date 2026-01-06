package com.ejcore.demo.model;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Projeto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeServico;
    private String status;
    private String contrato;
}
