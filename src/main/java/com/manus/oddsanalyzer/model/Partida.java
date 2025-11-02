package com.manus.oddsanalyzer.model;

import javax.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "partida")
public class Partida {

    @Id
    private Long id; // ID da API-Sports

    private String esporte; // Futebol, Basquete, Tenis

    private Long timeCasaId;
    private Long timeForaId;

    private String timeCasaNome;
    private String timeForaNome;

    private LocalDateTime dataHora;

    @Column(columnDefinition = "jsonb")
    private String estatisticasJson; // Dados estatísticos brutos da API-Sports

    private LocalDateTime ultimaAtualizacao;
}
