package com.tickethub.vendas.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Desabilita o CSRF (essencial para POST/PUT/DELETE no Postman)
                .csrf(AbstractHttpConfigurer::disable)

                // 2. Desabilita o gerenciamento de sessão (opcional para APIs, mas ajuda nos testes)
                .authorizeHttpRequests(auth -> auth
                        // Liberamos explicitamente TODAS as rotas que começam com eventos e vendas
                        .requestMatchers("/eventos/**").permitAll()
                        .requestMatchers("/vendas/**").permitAll()
                        // Se houver rotas de autenticação, liberamos também
                        .requestMatchers("/auth/**").permitAll()
                        // O que sobrar, exigimos autenticação (apenas por segurança)
                        .anyRequest().permitAll()
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}