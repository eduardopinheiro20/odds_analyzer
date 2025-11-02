package com.manus.oddsanalyzer.ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.manus.oddsanalyzer.model.Partida;
import com.manus.oddsanalyzer.service.OddsApiService;
import com.manus.oddsanalyzer.service.SportsDataService;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class AIService {

    private final SportsDataService sportsDataService;
    private final OddsApiService oddsApiService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public AIService(SportsDataService sportsDataService, OddsApiService oddsApiService) {
        this.sportsDataService = sportsDataService;
        this.oddsApiService = oddsApiService;
    }

    /**
     * Analisa uma partida e gera um Score de Oportunidade (0-100) e a melhor odd.
     * @param partidaId ID da partida
     * @param sportKey Chave do esporte para buscar odds em tempo real
     * @return Objeto de resultado da análise (Score e Melhor Odd)
     */
    public AnalysisResult analyzeMatch(Long partidaId, String sportKey) {
        // 1. Obter dados estatísticos (cache)
        Partida partida = sportsDataService.getPartidaComEstatisticas(partidaId)
                .orElseThrow(() -> new RuntimeException("Partida não encontrada."));

        // 2. Obter odds em tempo real
        String oddsJson = oddsApiService.getOdds(sportKey);

        // 3. Lógica de IA (Simulada)
        int score = calculateScore(partida.getEstatisticasJson(), oddsJson);
        String bestOdd = findBestOdd(oddsJson);

        return new AnalysisResult(score, bestOdd);
    }

    /**
     * Simulação da lógica de cálculo do Score de Oportunidade.
     * A lógica é baseada em fatores ponderados: H2H, Forma Recente, Desfalques e Valor da Odd.
     * @param estatisticasJson Dados estatísticos da partida
     * @param oddsJson Odds em tempo real
     * @return Score de Oportunidade (0-100)
     */
    private int calculateScore(String estatisticasJson, String oddsJson) {
        Random random = new Random();
        
        // Fatores de ponderação (simulados)
        double pesoH2H = 0.3;
        double pesoForma = 0.3;
        double pesoDesfalques = 0.2;
        double pesoValorOdd = 0.2;

        // Simulação de pontuações baseadas nos dados
        // Em um projeto real, esta parte faria o parsing do JSON e aplicaria regras de negócio/modelo de ML.
        
        // Simulação de H2H (40 a 90)
        double scoreH2H = 40 + random.nextDouble() * 50; 
        
        // Simulação de Forma Recente (30 a 80)
        double scoreForma = 30 + random.nextDouble() * 50; 
        
        // Simulação de Desfalques (50 a 100 - quanto maior, menor o impacto negativo)
        double scoreDesfalques = 50 + random.nextDouble() * 50; 
        
        // Simulação de Valor da Odd (20 a 100 - quanto maior, mais valor)
        double scoreValorOdd = 20 + random.nextDouble() * 80; 

        // Cálculo do Score Final Ponderado
        double scoreFinal = (scoreH2H * pesoH2H) + 
                            (scoreForma * pesoForma) + 
                            (scoreDesfalques * pesoDesfalques) + 
                            (scoreValorOdd * pesoValorOdd);

        // Normaliza para 0-100 e garante que o score seja um inteiro
        int finalScore = (int) Math.round(Math.min(100, Math.max(0, scoreFinal)));
        
        return finalScore;
    }

    /**
     * Simulação da lógica de encontrar a melhor odd (maior odd entre as casas).
     * @param oddsJson Odds em tempo real
     * @return String JSON da melhor odd
     */
    private String findBestOdd(String oddsJson) {
        try {
            JsonNode root = objectMapper.readTree(oddsJson);
            // Lógica para encontrar a maior odd (melhor preço) entre todos os bookmakers
            // ...
            // Simulação: Retorna um JSON simplificado da melhor odd
            return "{\"bookmaker\": \"Melhor Casa\", \"market\": \"H2H\", \"outcome\": \"Time Casa\", \"price\": 2.50}";
        } catch (Exception e) {
            return "{\"error\": \"Erro ao processar odds\"}";
        }
    }

    // Classe interna para o resultado da análise
    public static class AnalysisResult {
        public final int score;
        public final String melhorOddJson;

        public AnalysisResult(int score, String melhorOddJson) {
            this.score = score;
            this.melhorOddJson = melhorOddJson;
        }
    }
}
