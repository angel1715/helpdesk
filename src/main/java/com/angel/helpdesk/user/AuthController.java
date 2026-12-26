package com.angel.helpdesk.user;

import com.angel.helpdesk.common.ConflictException;
import com.angel.helpdesk.user.dto.RegisterRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository users;
    private final PasswordEncoder encoder;

    public AuthController(UserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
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
}