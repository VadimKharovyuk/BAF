package com.example.shop.integration.baf.config;

import com.example.shop.integration.baf.filter.BafApiKeyFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;

// Защита адресов, которыми пользуется BAF: вход только по ключу
@Configuration
public class BafSecurityConfig {

    // Отдельная цепочка для /api/baf/**. Проверяется раньше общей, поэтому @Order(1)
    @Bean
    @Order(1)
    public SecurityFilterChain bafFilterChain(HttpSecurity http,
                                              @Value("${baf.api-key}") String apiKey) throws Exception {
        return http
                .securityMatcher("/api/baf/**")
                // CSRF защищает браузер с cookie, а BAF присылает ключ в заголовке
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // фильтр не объявлен бином, иначе Spring Boot повесил бы его на все адреса
                .addFilterBefore(new BafApiKeyFilter(apiKey), AuthorizationFilter.class)
                // запросы без верного ключа уже отклонил фильтр
                .authorizeHttpRequests(requests -> requests.anyRequest().permitAll())
                .build();
    }
}
