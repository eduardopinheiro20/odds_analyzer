package com.manus.oddsanalyzer.controller.auth;

import com.manus.oddsanalyzer.model.Usuario;
import com.manus.oddsanalyzer.model.Usuario.Perfil;
import com.manus.oddsanalyzer.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Map<String, String> payload) {
        String email = payload.get("email");
        String password = payload.get("password");

        if (usuarioRepository.findByEmail(email).isPresent()) {
            return new ResponseEntity<>("Email já está em uso!", HttpStatus.BAD_REQUEST);
        }

        Usuario novoUsuario = new Usuario();
        novoUsuario.setEmail(email);
        novoUsuario.setSenhaHash(passwordEncoder.encode(password));
        novoUsuario.setPerfil(Perfil.USUARIO);

        // Cria o primeiro usuário como ADMIN para fins de demonstração
        if (usuarioRepository.count() == 0) {
            novoUsuario.setPerfil(Perfil.ADMIN);
        }

        usuarioRepository.save(novoUsuario);
        return new ResponseEntity<>("Usuário registrado com sucesso!", HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> payload) {
        String email = payload.get("email");
        String password = payload.get("password");

        Usuario usuario = usuarioRepository.findByEmail(email).orElse(null);

        if (usuario == null || !passwordEncoder.matches(password, usuario.getSenhaHash())) {
            return new ResponseEntity<>("Credenciais inválidas!", HttpStatus.UNAUTHORIZED);
        }

        // Em um sistema real, um JWT seria gerado aqui.
        // Para simplificar, retornamos o perfil e um token simulado.
        return ResponseEntity.ok(Map.of(
            "message", "Login bem-sucedido!",
            "token", "simulated-jwt-token",
            "perfil", usuario.getPerfil().name(),
            "userId", usuario.getId()
        ));
    }
}
