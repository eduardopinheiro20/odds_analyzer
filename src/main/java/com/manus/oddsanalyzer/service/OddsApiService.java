package com.manus.oddsanalyzer.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OddsApiService {

    @Value("${api.odds.key}")
    private String apiKey;

    private final String BASE_URL = "https://api.the-odds-api.com/v4/sports";
    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Busca as odds em tempo real para um esporte específico.
     * @param sportKey Chave do esporte (ex: soccer_epl, basketball_nba)
     * @return String JSON com as odds
     */
    public String getOdds(String sportKey) {
        // Exemplo de URL: https://api.the-odds-api.com/v4/sports/soccer_epl/odds/?apiKey=YOUR_API_KEY&regions=eu&markets=h2h&oddsFormat=decimal
        String url = String.format("%s/%s/odds/?apiKey=%s&regions=eu,us&markets=h2h,spreads,totals&oddsFormat=decimal",
                BASE_URL, sportKey, apiKey);

        // Em um projeto real, seria necessário um tratamento de erro mais robusto e
        // mapeamento do JSON para objetos Java. Por enquanto, retornamos a string JSON.
        try {
            return restTemplate.getForObject(url, String.class);
        } catch (Exception e) {
            // Logar o erro
            return "{\"error\": \"Erro ao buscar odds: " + e.getMessage() + "\"}";
        }
    }
}
