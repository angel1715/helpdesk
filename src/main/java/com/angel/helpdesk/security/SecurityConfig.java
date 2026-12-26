package com.angel.helpdesk.security;

import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration                                    // Clase de configuración
public class SecurityConfig {

    @Bean                                         // Objeto que Spring administra
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();       // Algoritmo para hashear claves
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        var roles = new JwtGrantedAuthoritiesConverter();
        roles.setAuthoritiesClaimName("role");     // Lee el rol del token
        roles.setAuthorityPrefix("ROLE_");         // Formato que espera Spring
        var converter = new JwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(roles);

        return http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))  // Sin sesiones
                .authorizeHttpRequests(a -> a
                        .requestMatchers("/api/auth/**", "/error").permitAll()     // Público
                        .requestMatchers(HttpMethod.PATCH, "/api/tickets/*/status")
                        .hasAnyRole("AGENT", "ADMIN")                          // Solo soporte
                        .anyRequest().authenticated())                             // Lo demás exige token
                .oauth2ResourceServer(o -> o.jwt(j -> j.jwtAuthenticationConverter(converter)))
                .build();
    }
}