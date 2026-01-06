package com.ejcore.demo.model;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime; 

@Entity
@Data

public class Comercial {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeCliente;
    private LocalDateTime dataHora;
    private String linkMeet;
    private String status;
    private String objetivo;

    @Column(columnDefinition = "TEXT")
    private String observacoes;
    
}
