package com.example.shop.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

// Защита сайта и API покупателя
@Configuration
public class SecurityConfig {

    // Все адреса, кроме /api/baf/**. Пока открыты, CSRF включён по умолчанию
    @Bean
    @Order(2)
    public SecurityFilterChain siteFilterChain(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests(requests -> requests.anyRequest().permitAll())
                .build();
    }
}
