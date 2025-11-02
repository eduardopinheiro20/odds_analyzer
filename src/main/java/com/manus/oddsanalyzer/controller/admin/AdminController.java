package com.manus.oddsanalyzer.controller.admin;

import com.manus.oddsanalyzer.model.Usuario;
import com.manus.oddsanalyzer.repository.AnaliseRepository;
import com.manus.oddsanalyzer.repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UsuarioRepository usuarioRepository;
    private final AnaliseRepository analiseRepository;

    public AdminController(UsuarioRepository usuarioRepository, AnaliseRepository analiseRepository) {
        this.usuarioRepository = usuarioRepository;
        this.analiseRepository = analiseRepository;
    }

    @GetMapping("/usuarios")
    public ResponseEntity<List<Usuario>> getAllUsers() {
        return ResponseEntity.ok(usuarioRepository.findAll());
    }

    @DeleteMapping("/usuarios/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        if (!usuarioRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        usuarioRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/estatisticas")
    public ResponseEntity<Map<String, Object>> getStats() {
        long totalUsuarios = usuarioRepository.count();
        long totalAnalises = analiseRepository.count();

        // Simulação de estatísticas mais complexas
        return ResponseEntity.ok(Map.of(
            "totalUsuarios", totalUsuarios,
            "totalAnalises", totalAnalises,
            "analiseHoje", 45, // Simulado
            "scoreMedio", 72 // Simulado
        ));
    }

    // Placeholder para configurações (seria implementado com uma tabela de Configurações)
    @GetMapping("/configuracoes")
    public ResponseEntity<Map<String, Object>> getConfigs() {
        return ResponseEntity.ok(Map.of(
            "apiOdds", "YOUR_ODDS_API_KEY",
            "apiSports", "YOUR_SPORTS_API_KEY",
            "updateInterval", 24,
            "maxAnalises", 100
        ));
    }

    @PutMapping("/configuracoes")
    public ResponseEntity<?> saveConfigs(@RequestBody Map<String, Object> configs) {
        // Lógica para salvar as configurações no banco de dados
        return ResponseEntity.ok(Map.of("message", "Configurações salvas com sucesso!"));
    }
}
