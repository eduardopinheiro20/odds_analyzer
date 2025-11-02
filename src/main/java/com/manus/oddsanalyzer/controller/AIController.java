package com.manus.oddsanalyzer.controller;

import com.manus.oddsanalyzer.ai.AIService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    private final AIService aiService;

    public AIController(AIService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/analyze/{partidaId}")
    public ResponseEntity<AIService.AnalysisResult> analyzeMatch(
            @PathVariable Long partidaId,
            @RequestParam String sportKey) {
        try {
            AIService.AnalysisResult result = aiService.analyzeMatch(partidaId, sportKey);
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }
}
