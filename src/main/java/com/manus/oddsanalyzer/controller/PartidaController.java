package com.manus.oddsanalyzer.controller;

import com.manus.oddsanalyzer.model.Partida;
import com.manus.oddsanalyzer.service.OddsApiService;
import com.manus.oddsanalyzer.service.SportsDataService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/partidas")
public class PartidaController {

    private final OddsApiService oddsApiService;
    private final SportsDataService sportsDataService;

    public PartidaController(OddsApiService oddsApiService, SportsDataService sportsDataService) {
        this.oddsApiService = oddsApiService;
        this.sportsDataService = sportsDataService;
    }

    @GetMapping("/{partidaId}")
    public ResponseEntity<Partida> getPartida(@PathVariable Long partidaId) {
        Optional<Partida> partida = sportsDataService.getPartidaComEstatisticas(partidaId);
        return partida.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{sportKey}/odds")
    public ResponseEntity<String> getOddsEmTempoReal(@PathVariable String sportKey) {
        String oddsJson = oddsApiService.getOdds(sportKey);
        return ResponseEntity.ok(oddsJson);
    }

    // Endpoint para simular a busca de estatísticas (será usado pela IA)
    @GetMapping("/estatisticas/{endpoint}")
    public ResponseEntity<String> getEstatisticas(@PathVariable String endpoint) {
        String estatisticasJson = sportsDataService.getEstatisticasDaApi(endpoint);
        return ResponseEntity.ok(estatisticasJson);
    }
}
