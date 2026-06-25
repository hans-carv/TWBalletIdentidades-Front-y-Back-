package com.qv.ballet_api.service;

import com.qv.ballet_api.entity.Usuario;
import com.qv.ballet_api.repository.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@Slf4j
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, JwtEncoder jwtEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtEncoder = jwtEncoder;
    }

    public Usuario registar(Usuario usuario) {
        log.info("Registrando nuevo usuario: {}", usuario.getEmail());
        String contraseniaEncriptada = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(contraseniaEncriptada);

        usuario.setRol(Usuario.Rol.ROLE_USER);
        usuario.setActivo(true);

        return usuarioRepository.save(usuario);
    }

    public String login(String email, String passwordPlana) {
        log.info("Intento de inicio de sesión para el correo: {}", email);
        Usuario user = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (passwordEncoder.matches(passwordPlana, user.getPassword())) {
            log.info("Login exitoso para: {}", email);

            Instant now = Instant.now();
            JwtClaimsSet claims = JwtClaimsSet.builder()
                    .issuer("http://localhost:8080")
                    .issuedAt(now)
                    .expiresAt(now.plus(2, ChronoUnit.HOURS))
                    .subject(user.getEmail())
                    .claim("roles", List.of(user.getRol().name()))
                    .build();

            return jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
        } else {
            log.warn("Contraseña incorrecta para el correo: {}", email);
            throw new RuntimeException("Contraseña incorrecta");
        }
    }
}