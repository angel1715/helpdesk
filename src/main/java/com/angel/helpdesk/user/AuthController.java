package com.angel.helpdesk.user;

import com.angel.helpdesk.common.ConflictException;
import com.angel.helpdesk.user.dto.LoginRequest;
import com.angel.helpdesk.user.dto.LoginResponse;
import com.angel.helpdesk.user.dto.RegisterRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final JwtEncoder jwtEncoder;

    public AuthController(UserRepository users, PasswordEncoder encoder, JwtEncoder jwtEncoder) {
        this.users = users;
        this.encoder = encoder;
        this.jwtEncoder = jwtEncoder;
    }
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public void register(@Valid @RequestBody RegisterRequest request) {
        if (users.existsByEmail(request.email())) {
            throw new ConflictException("El correo ya está registrado");
        }
        users.save(new User(request.email(),
                encoder.encode(request.password()),  // Convierte la clave en hash
                Role.USER));                         // Nadie elige su propio rol
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        User user = users.findByEmail(request.email())
                .filter(u -> encoder.matches(request.password(), u.getPassword()))  // Compara con el hash
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Credenciales inválidas"));         // 401

        Instant now = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()      // Datos dentro del token
                .subject(user.getEmail())                 // Quién es
                .claim("role", user.getRole().name())     // Qué rol tiene
                .issuedAt(now)
                .expiresAt(now.plusSeconds(3600))         // Vence en 1 hora
                .build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();  // Tipo de firma

        return new LoginResponse(jwtEncoder
                .encode(JwtEncoderParameters.from(header, claims))
                .getTokenValue());
    }
}