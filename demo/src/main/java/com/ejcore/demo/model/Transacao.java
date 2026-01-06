package com.ejcore.demo.model;
import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity @Data
public class Transacao {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descricao;
    private BigDecimal valor;
    private String tipo; // ENTRADA ou SAIDA
}