package com.safetyapp.investigacao.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Investigacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String localizacao;
    private String descricao;
    private LocalDateTime dataOcorrencia;
    private String status; // ABERTA, FECHADA
}