package com.angel.helpdesk.security;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration                                    // Clase de configuración
public class SecurityConfig {

    @Bean                                         // Objeto que Spring administra
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();       // Algoritmo para hashear claves
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(a -> a.anyRequest().permitAll())  // TEMPORAL: todo abierto
                .build();
    }
}