package com.manus.oddsanalyzer.model;

import javax.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "analise")
public class Analise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "partida_id", nullable = false)
    private Partida partida;

    private Integer scoreOportunidade; // 0 a 100

    @Column(columnDefinition = "jsonb")
    private String melhorOddJson; // A melhor odd encontrada no momento da análise

    private LocalDateTime dataAnalise = LocalDateTime.now();

    private Boolean favorito = false;
}
